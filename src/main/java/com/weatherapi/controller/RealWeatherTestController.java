package com.weatherapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/v1/real-weather")
public class RealWeatherTestController {
    @Autowired
    private RestTemplate restTemplate;
    
    @Value("${openweathermap.api.key:}")
    private String apiKey;
    
    //private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    @GetMapping("/test")
    public String testRealWeather(@RequestParam String city, @RequestParam String country) {
        try {
            if (apiKey == null || apiKey.isEmpty()) {
                return "API key not configured. Please set OPENWEATHER_API_KEY environment variable.";
            }
            
            String url = String.format("http://api.openweathermap.org/data/2.5/weather?q=%s,%s&appid=%s&units=metric", 
                city, country, apiKey);
            
            String response = restTemplate.getForObject(url, String.class);
            
            if (response == null) {
                return "No response from OpenWeatherMap API";
            }
            
            JsonNode jsonNode = objectMapper.readTree(response);
            
            if (jsonNode.has("cod") && jsonNode.get("cod").asInt() != 200) {
                return "API Error: " + jsonNode.get("message").asText();
            }
            
            JsonNode main = jsonNode.get("main");
            double temp = main.get("temp").asDouble();
            double feelsLike = main.get("feels_like").asDouble();
            int humidity = main.get("humidity").asInt();
            int pressure = main.get("pressure").asInt();
            
            JsonNode wind = jsonNode.get("wind");
            double windSpeed = wind.get("speed").asDouble();
            
            JsonNode weather = jsonNode.get("weather").get(0);
            String description = weather.get("description").asText();
            
            return String.format("Real Weather for %s, %s:\n" +
                "Temperature: %.1f°C\n" +
                "Feels Like: %.1f°C\n" +
                "Humidity: %d%%\n" +
                "Pressure: %d hPa\n" +
                "Wind Speed: %.1f m/s\n" +
                "Description: %s", 
                city, country, temp, feelsLike, humidity, pressure, windSpeed, description);
                
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
} 