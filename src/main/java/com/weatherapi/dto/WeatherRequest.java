package com.weatherapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class WeatherRequest {
    
    @NotBlank(message = "City name is required")
    @Size(min = 1, max = 100, message = "City name must be between 1 and 100 characters")
    private String city;
    
    @NotBlank(message = "Country code is required")
    @Size(min = 2, max = 3, message = "Country code must be 2-3 characters")
    private String country;
    
    public WeatherRequest() {}
    
    public WeatherRequest(String city, String country) {
        this.city = city;
        this.country = country;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
} 