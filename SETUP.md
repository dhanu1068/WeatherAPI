# Weather API Setup Guide

## Prerequisites Installation

### 1. Install Java 17 or higher

1. Download OpenJDK 17 from: https://adoptium.net/
2. Run the installer and follow the setup wizard
3. Verify installation:
   ```bash
   java --version
   ```

### 2. Install Maven 3.6 or higher

#### Option A: Manual Installation
1. Download Maven from: https://maven.apache.org/download.cgi
2. Extract to `C:\Program Files\Apache\maven`
3. Add `C:\Program Files\Apache\maven\bin` to your PATH environment variable
4. Verify installation:
   ```bash
   mvn --version
   ```

#### Option B: Using Chocolatey (if installed)
```bash
choco install maven
```

#### Option C: Using Scoop (if installed)
```bash
scoop install maven
```

### 3. Verify Installation

Run these commands to verify everything is installed correctly:

```bash
java --version
mvn --version
```

## Running the Application

### 1. Build the Project
```bash
mvn clean install
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. Test the API

#### Using cURL:
```bash
# Get weather for London
curl -X POST http://localhost:8080/api/v1/weather \
  -H "Content-Type: application/json" \
  -d "{\"city\": \"London\", \"country\": \"UK\"}"

# Get all weather data
curl http://localhost:8080/api/v1/weather

# Health check
curl http://localhost:8080/api/v1/weather/health
```

#### Using Postman:
1. Open Postman
2. Create a new request
3. Set method to POST
4. Set URL to: `http://localhost:8080/api/v1/weather`
5. Set Headers: `Content-Type: application/json`
6. Set Body (raw JSON):
   ```json
   {
     "city": "New York",
     "country": "US"
   }
   ```

## Available Endpoints

- **POST** `/api/v1/weather` - Get weather data for a city
- **GET** `/api/v1/weather` - Get all weather data
- **GET** `/api/v1/weather/{id}` - Get weather by ID
- **GET** `/api/v1/weather/city/{city}` - Get weather by city
- **GET** `/api/v1/weather/country/{country}` - Get weather by country
- **GET** `/api/v1/weather/temperature?minTemp=10&maxTemp=25` - Get weather by temperature range
- **PUT** `/api/v1/weather` - Update weather data
- **DELETE** `/api/v1/weather/{id}` - Delete weather data
- **GET** `/api/v1/weather/health` - Health check

## Additional URLs

- **H2 Database Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:weatherdb`
  - Username: `sa`
  - Password: `password`

- **Actuator Endpoints**:
  - Health: http://localhost:8080/actuator/health
  - Info: http://localhost:8080/actuator/info
  - Metrics: http://localhost:8080/actuator/metrics

## Troubleshooting

### Common Issues:

1. **"mvn is not recognized"**
   - Make sure Maven is installed and added to PATH
   - Restart your terminal/command prompt after adding to PATH

2. **"java is not recognized"**
   - Make sure Java is installed and JAVA_HOME is set
   - Restart your terminal/command prompt

3. **Port 8080 already in use**
   - Change the port in `application.yml`:
     ```yaml
     server:
       port: 8081
     ```

4. **Build fails**
   - Make sure you have Java 17 or higher
   - Try: `mvn clean install -U`

## Development

### IDE Setup

#### IntelliJ IDEA:
1. Open the project folder
2. Import as Maven project
3. Run `WeatherApiApplication.java`

#### Eclipse:
1. Import as Maven project
2. Run as Spring Boot App

#### VS Code:
1. Install Java Extension Pack
2. Open the project folder
3. Run the application from the Run and Debug panel

### Useful Commands

```bash
# Clean and build
mvn clean install

# Run tests
mvn test

# Run with specific profile
mvn spring-boot:run -Dspring.profiles.active=dev

# Package as JAR
mvn package

# Run JAR file
java -jar target/weather-api-0.0.1-SNAPSHOT.jar
``` 