# Weather API

A comprehensive Weather API built with Spring Boot that provides weather information for cities around the world. This API includes features like caching, database persistence, and realistic weather data simulation.

## Features

- 🌤️ **Weather Data Management**: Get, create, update, and delete weather information
- 🔍 **Advanced Search**: Search by city, country, and temperature ranges
- 💾 **Database Persistence**: H2 in-memory database with JPA
- ⚡ **Caching**: Built-in caching for improved performance
- 🔧 **RESTful API**: Complete CRUD operations with proper HTTP methods
- ✅ **Validation**: Input validation with detailed error messages
- 📊 **Health Monitoring**: Actuator endpoints for monitoring
- 🎯 **Cross-Origin Support**: CORS enabled for frontend integration
- 🎨 **Modern Web Interface**: Beautiful, responsive frontend with real-time updates

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database**
- **Spring Cache**
- **Spring Actuator**
- **Maven**

## Project Structure

```
src/
├── main/
│   ├── java/com/weatherapi/
│   │   ├── WeatherApiApplication.java
│   │   ├── config/
│   │   │   └── WeatherConfig.java
│   │   ├── controller/
│   │   │   └── WeatherController.java
│   │   ├── dto/
│   │   │   ├── WeatherRequest.java
│   │   │   └── WeatherResponse.java
│   │   ├── exception/
│   │   │   └── GlobalExceptionHandler.java
│   │   ├── model/
│   │   │   └── WeatherData.java
│   │   ├── repository/
│   │   │   └── WeatherRepository.java
│   │   └── service/
│   │       └── WeatherService.java
│   └── resources/
│       ├── application.yml
│       └── static/
│           ├── index.html
│           ├── css/
│           │   └── style.css
│           └── js/
│               └── weather.js
└── test/
    └── java/com/weatherapi/
        └── WeatherApiApplicationTests.java
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd weather-api
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## Web Interface

Once the application is running, you can access the web interface at:
- **Main Dashboard**: `http://localhost:8080`

The web interface provides:
- 🌤️ **Weather Search**: Search for weather by city and country
- 📊 **Weather Display**: Beautiful cards showing detailed weather information
- 🔍 **Advanced Filters**: Search by city, country, or temperature range
- 📱 **Responsive Design**: Works perfectly on desktop, tablet, and mobile
- ⚡ **Real-time Updates**: Instant updates when searching or modifying data

## API Documentation

### Base URL
```
http://localhost:8080/api/v1/weather
```

### Endpoints

#### 1. Get Weather Data
```http
POST /api/v1/weather
Content-Type: application/json

{
  "city": "London",
  "country": "UK"
}
```

#### 2. Get All Weather Data
```http
GET /api/v1/weather
```

#### 3. Get Weather by ID
```http
GET /api/v1/weather/{id}
```

#### 4. Get Weather by City
```http
GET /api/v1/weather/city/{city}
```

#### 5. Get Weather by Country
```http
GET /api/v1/weather/country/{country}
```

#### 6. Get Weather by Temperature Range
```http
GET /api/v1/weather/temperature?minTemp=10&maxTemp=25
```

#### 7. Update Weather Data
```http
PUT /api/v1/weather
Content-Type: application/json

{
  "city": "London",
  "country": "UK"
}
```

#### 8. Delete Weather Data
```http
DELETE /api/v1/weather/{id}
```

#### 9. Health Check
```http
GET /api/v1/weather/health
```

### Response Format

```json
{
  "id": 1,
  "city": "London",
  "country": "UK",
  "temperature": 15.5,
  "feelsLike": 14.2,
  "humidity": 65,
  "pressure": 1013,
  "windSpeed": 8.5,
  "windDirection": "SW",
  "description": "Mild",
  "icon": "🌤️",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

## Additional Features

### Database Console
Access the H2 database console at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:weatherdb`
- Username: `sa`
- Password: `password`

### Actuator Endpoints
- Health Check: `http://localhost:8080/actuator/health`
- Application Info: `http://localhost:8080/actuator/info`
- Metrics: `http://localhost:8080/actuator/metrics`

## Testing the API

### Using cURL

1. **Get weather for a city:**
   ```bash
   curl -X POST http://localhost:8080/api/v1/weather \
     -H "Content-Type: application/json" \
     -d '{"city": "New York", "country": "US"}'
   ```

2. **Get all weather data:**
   ```bash
   curl http://localhost:8080/api/v1/weather
   ```

3. **Get weather by city:**
   ```bash
   curl http://localhost:8080/api/v1/weather/city/London
   ```

### Using Postman

Import the following collection:

```json
{
  "info": {
    "name": "Weather API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Get Weather",
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"city\": \"London\",\n  \"country\": \"UK\"\n}"
        },
        "url": {
          "raw": "http://localhost:8080/api/v1/weather",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["api", "v1", "weather"]
        }
      }
    }
  ]
}
```

## Configuration

The application can be configured through `application.yml`:

- **Server Port**: Default 8080
- **Database**: H2 in-memory database
- **Caching**: Simple cache implementation
- **Logging**: Debug level for development

## Future Enhancements

- [ ] Integration with real weather APIs (OpenWeatherMap, WeatherAPI)
- [ ] Authentication and authorization
- [ ] Rate limiting
- [ ] Weather forecasting
- [ ] Historical weather data
- [ ] Weather alerts
- [ ] Unit tests and integration tests
- [ ] Docker containerization
- [ ] Kubernetes deployment

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License. 
