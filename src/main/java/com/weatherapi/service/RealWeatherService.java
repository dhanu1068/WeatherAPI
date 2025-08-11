package com.weatherapi.service;

import com.weatherapi.dto.WeatherRequest;
import com.weatherapi.model.WeatherData;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class RealWeatherService {
    
    @Value("${openweathermap.api.key:}")
    private String apiKey;
    
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    private static final String OPENWEATHER_API_URL = "http://api.openweathermap.org/data/2.5/weather";
    
    public WeatherData getRealWeatherData(WeatherRequest request) {
        try {
            // Build API URL
            String url = String.format("%s?q=%s,%s&appid=%s&units=metric", 
                OPENWEATHER_API_URL, 
                request.getCity(), 
                request.getCountry(), 
                apiKey);
            
            // Make API call
            String response = restTemplate.getForObject(url, String.class);
            
            if (response == null) {
                throw new RuntimeException("No response from OpenWeatherMap API");
            }
            
            // Parse JSON response
            JsonNode jsonNode = objectMapper.readTree(response);
            
            // Check for API errors
            if (jsonNode.has("cod") && jsonNode.get("cod").asInt() != 200) {
                throw new RuntimeException("Weather API error: " + jsonNode.get("message").asText());
            }
            
            // Extract weather data
            WeatherData weatherData = new WeatherData(request.getCity(), request.getCountry());
            
            // Temperature data
            JsonNode main = jsonNode.get("main");
            weatherData.setTemperature(main.get("temp").asDouble());
            weatherData.setFeelsLike(main.get("feels_like").asDouble());
            weatherData.setHumidity(main.get("humidity").asInt());
            weatherData.setPressure(main.get("pressure").asInt());
            
            // Wind data
            JsonNode wind = jsonNode.get("wind");
            weatherData.setWindSpeed(wind.get("speed").asDouble());
            weatherData.setWindDirection(getWindDirection(wind.get("deg").asDouble()));
            
            // Weather description
            JsonNode weather = jsonNode.get("weather").get(0);
            weatherData.setDescription(weather.get("description").asText());
            weatherData.setIcon(getWeatherIcon(weather.get("main").asText()));
            
            return weatherData;
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch real weather data: " + e.getMessage(), e);
        }
    }
    
    private String getWindDirection(double degrees) {
        String[] directions = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
        int index = (int) Math.round(degrees / 45) % 8;
        return directions[index];
    }
    
    private String getWeatherIcon(String weatherMain) {
        switch (weatherMain.toLowerCase()) {
            case "thunderstorm":
                return "⛈️";
            case "drizzle":
                return "🌦️";
            case "rain":
                return "🌧️";
            case "snow":
                return "❄️";
            case "mist":
            case "smoke":
            case "haze":
            case "dust":
            case "fog":
                return "🌫️";
            case "clear":
                return "☀️";
            case "clouds":
                return "☁️";
            default:
                return "🌤️";
        }
    }
} 