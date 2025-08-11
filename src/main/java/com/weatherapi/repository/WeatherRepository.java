package com.weatherapi.repository;

import com.weatherapi.model.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WeatherRepository extends JpaRepository<WeatherData, Long> {
    
    Optional<WeatherData> findByCityAndCountry(String city, String country);
    
    List<WeatherData> findByCityContainingIgnoreCase(String city);
    
    List<WeatherData> findByCountryContainingIgnoreCase(String country);
    
    @Query("SELECT w FROM WeatherData w WHERE w.temperature BETWEEN :minTemp AND :maxTemp")
    List<WeatherData> findByTemperatureRange(@Param("minTemp") Double minTemp, @Param("maxTemp") Double maxTemp);
    
    @Query("SELECT w FROM WeatherData w WHERE w.humidity > :humidity")
    List<WeatherData> findByHumidityGreaterThan(@Param("humidity") Integer humidity);
    
    boolean existsByCityAndCountry(String city, String country);
} 