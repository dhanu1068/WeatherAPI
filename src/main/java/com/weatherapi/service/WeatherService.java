package com.weatherapi.service;

import com.weatherapi.dto.WeatherRequest;
import com.weatherapi.dto.WeatherResponse;
import com.weatherapi.model.WeatherData;
import com.weatherapi.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class WeatherService {
    
    @Autowired
    private WeatherRepository weatherRepository;
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private RealWeatherService realWeatherService;
    
    private final Random random = new Random();
    
    @Cacheable(value = "weather", key = "#request.city + '_' + #request.country")
    public WeatherResponse getWeatherData(WeatherRequest request) {
        // Check if we have cached data in database
        Optional<WeatherData> existingData = weatherRepository.findByCityAndCountry(request.getCity(), request.getCountry());
        
        if (existingData.isPresent()) {
            return convertToResponse(existingData.get());
        }
        
        // Simulate external weather API call (in real scenario, you'd call OpenWeatherMap or similar)
        WeatherData weatherData = fetchWeatherFromExternalAPI(request);
        WeatherData savedData = weatherRepository.save(weatherData);
        
        return convertToResponse(savedData);
    }
    
    public List<WeatherResponse> getAllWeatherData() {
        return weatherRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    public Optional<WeatherResponse> getWeatherById(Long id) {
        return weatherRepository.findById(id)
                .map(this::convertToResponse);
    }
    
    public List<WeatherResponse> getWeatherByCity(String city) {
        return weatherRepository.findByCityContainingIgnoreCase(city)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    public List<WeatherResponse> getWeatherByCountry(String country) {
        return weatherRepository.findByCountryContainingIgnoreCase(country)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    public List<WeatherResponse> getWeatherByTemperatureRange(Double minTemp, Double maxTemp) {
        return weatherRepository.findByTemperatureRange(minTemp, maxTemp)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @CacheEvict(value = "weather", key = "#request.city + '_' + #request.country")
    public WeatherResponse updateWeatherData(WeatherRequest request) {
        Optional<WeatherData> existingData = weatherRepository.findByCityAndCountry(request.getCity(), request.getCountry());
        
        if (existingData.isPresent()) {
            WeatherData updatedData = fetchWeatherFromExternalAPI(request);
            updatedData.setId(existingData.get().getId());
            updatedData.setCreatedAt(existingData.get().getCreatedAt());
            WeatherData savedData = weatherRepository.save(updatedData);
            return convertToResponse(savedData);
        }
        
        return getWeatherData(request);
    }
    
    public void deleteWeatherData(Long id) {
        weatherRepository.deleteById(id);
    }
    
    private WeatherData fetchWeatherFromExternalAPI(WeatherRequest request) {
        try {
            // Try to get real weather data first
            return realWeatherService.getRealWeatherData(request);
        } catch (Exception e) {
            // Fallback to simulated data if real API fails
            System.out.println("Using simulated weather data due to: " + e.getMessage());
            return generateSimulatedWeatherData(request);
        }
    }
    
    private WeatherData generateSimulatedWeatherData(WeatherRequest request) {
        // Simulate external API call with realistic weather data
        WeatherData weatherData = new WeatherData(request.getCity(), request.getCountry());
        
        // Generate realistic weather data based on city/country
        double temperature = generateTemperature(request.getCity());
        weatherData.setTemperature(temperature);
        
        // More realistic "feels like" temperature
        double feelsLikeVariation = (random.nextDouble() * 4) - 2; // ±2°C variation
        weatherData.setFeelsLike(Math.round((temperature + feelsLikeVariation) * 10.0) / 10.0);
        
        // More realistic humidity based on temperature
        int humidity;
        if (temperature > 30) {
            humidity = random.nextInt(30) + 40; // 40-70% for hot weather
        } else if (temperature < 10) {
            humidity = random.nextInt(20) + 60; // 60-80% for cold weather
        } else {
            humidity = random.nextInt(30) + 50; // 50-80% for moderate weather
        }
        weatherData.setHumidity(humidity);
        
        // Realistic pressure (1000-1020 hPa is normal)
        weatherData.setPressure(random.nextInt(20) + 1000);
        
        // More realistic wind speed (0-15 m/s)
        double windSpeed = random.nextDouble() * 15;
        weatherData.setWindSpeed(Math.round(windSpeed * 10.0) / 10.0);
        
        weatherData.setWindDirection(generateWindDirection());
        weatherData.setDescription(generateWeatherDescription(temperature));
        weatherData.setIcon(generateWeatherIcon(weatherData.getDescription()));
        
        return weatherData;
    }
    
    private double generateTemperature(String city) {
        // More realistic temperature generation based on city name
        String cityLower = city.toLowerCase();
        int hash = cityLower.hashCode();
        
        // Base temperatures for different regions
        double baseTemp;
        if (cityLower.contains("bangalore") || cityLower.contains("mumbai") || cityLower.contains("delhi")) {
            baseTemp = 28.0; // Indian cities - warm (higher base for Bangalore)
        } else if (cityLower.contains("london") || cityLower.contains("paris") || cityLower.contains("berlin")) {
            baseTemp = 15.0; // European cities - moderate
        } else if (cityLower.contains("new york") || cityLower.contains("chicago") || cityLower.contains("boston")) {
            baseTemp = 20.0; // US cities - moderate
        } else if (cityLower.contains("tokyo") || cityLower.contains("seoul")) {
            baseTemp = 18.0; // Asian cities - moderate
        } else if (cityLower.contains("sydney") || cityLower.contains("melbourne")) {
            baseTemp = 22.0; // Australian cities - warm
        } else {
            baseTemp = 20.0; // Default temperature
        }
        
        // Add realistic variation based on hash
        double variation = (hash % 15) - 5; // ±5°C variation (smaller range)
        double temperature = baseTemp + variation;
        
        // Ensure temperature is within realistic bounds for each region
        if (cityLower.contains("bangalore") || cityLower.contains("mumbai") || cityLower.contains("delhi")) {
            temperature = Math.max(20, Math.min(35, temperature)); // Indian cities: 20-35°C
        } else {
            temperature = Math.max(-5, Math.min(40, temperature)); // Other cities: -5 to 40°C
        }
        
        // Round to 1 decimal place
        return Math.round(temperature * 10.0) / 10.0;
    }
    
    private String generateWindDirection() {
        String[] directions = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
        return directions[random.nextInt(directions.length)];
    }
    
    private String generateWeatherDescription(double temperature) {
        if (temperature < 0) {
            return "Freezing";
        } else if (temperature < 10) {
            return "Cold";
        } else if (temperature < 20) {
            return "Cool";
        } else if (temperature < 25) {
            return "Mild";
        } else if (temperature < 30) {
            return "Warm";
        } else if (temperature < 35) {
            return "Hot";
        } else {
            return "Very Hot";
        }
    }
    
    private String generateWeatherIcon(String description) {
        switch (description.toLowerCase()) {
            case "freezing":
                return "❄️";
            case "cold":
                return "🌡️";
            case "cool":
                return "🌤️";
            case "mild":
                return "🌤️";
            case "warm":
                return "☀️";
            case "hot":
                return "☀️";
            case "very hot":
                return "🔥";
            default:
                return "🌤️";
        }
    }
    
    private WeatherResponse convertToResponse(WeatherData weatherData) {
        return new WeatherResponse(
                weatherData.getId(),
                weatherData.getCity(),
                weatherData.getCountry(),
                weatherData.getTemperature(),
                weatherData.getFeelsLike(),
                weatherData.getHumidity(),
                weatherData.getPressure(),
                weatherData.getWindSpeed(),
                weatherData.getWindDirection(),
                weatherData.getDescription(),
                weatherData.getIcon(),
                weatherData.getCreatedAt(),
                weatherData.getUpdatedAt()
        );
    }
} 