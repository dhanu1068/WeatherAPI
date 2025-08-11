package com.weatherapi.controller;

import com.weatherapi.dto.WeatherRequest;
import com.weatherapi.dto.WeatherResponse;
import com.weatherapi.service.WeatherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/weather")
@CrossOrigin(origins = "*")
public class GITWeatherController {
    
    @Autowired
    private WeatherService weatherService;
    
    @PostMapping
    public ResponseEntity<WeatherResponse> getWeatherData(@Valid @RequestBody WeatherRequest request) {
        WeatherResponse response = weatherService.getWeatherData(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<WeatherResponse>> getAllWeatherData() {
        List<WeatherResponse> responses = weatherService.getAllWeatherData();
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<WeatherResponse> getWeatherById(@PathVariable Long id) {
        Optional<WeatherResponse> response = weatherService.getWeatherById(id);
        return response.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/city/{city}")
    public ResponseEntity<List<WeatherResponse>> getWeatherByCity(@PathVariable String city) {
        List<WeatherResponse> responses = weatherService.getWeatherByCity(city);
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/country/{country}")
    public ResponseEntity<List<WeatherResponse>> getWeatherByCountry(@PathVariable String country) {
        List<WeatherResponse> responses = weatherService.getWeatherByCountry(country);
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/temperature")
    public ResponseEntity<List<WeatherResponse>> getWeatherByTemperatureRange(
            @RequestParam Double minTemp,
            @RequestParam Double maxTemp) {
        List<WeatherResponse> responses = weatherService.getWeatherByTemperatureRange(minTemp, maxTemp);
        return ResponseEntity.ok(responses);
    }
    
    @PutMapping
    public ResponseEntity<WeatherResponse> updateWeatherData(@Valid @RequestBody WeatherRequest request) {
        WeatherResponse response = weatherService.updateWeatherData(request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWeatherData(@PathVariable Long id) {
        weatherService.deleteWeatherData(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Weather API is running!");
    }
} 