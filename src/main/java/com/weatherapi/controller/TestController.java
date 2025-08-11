package com.weatherapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/test")
public class TestController {
    
    @GetMapping("/temperature")
    public String testTemperature(@RequestParam String city) {
        // Test the temperature generation logic
        String cityLower = city.toLowerCase();
        int hash = cityLower.hashCode();
        
        double baseTemp;
        if (cityLower.contains("bangalore") || cityLower.contains("mumbai") || cityLower.contains("delhi")) {
            baseTemp = 25.0; // Indian cities - warm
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
        
        double variation = (hash % 20) - 10; // ±10°C variation
        double temperature = baseTemp + variation;
        temperature = Math.max(-10, Math.min(45, temperature));
        temperature = Math.round(temperature * 10.0) / 10.0;
        
        return String.format("City: %s, Base Temp: %.1f, Variation: %.1f, Final Temp: %.1f°C", 
            city, baseTemp, variation, temperature);
    }
} 