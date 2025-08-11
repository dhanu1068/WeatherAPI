# Eclipse Setup Guide for Weather API

## Prerequisites

### 1. Install Java 17 or higher
- Download from: https://adoptium.net/
- Install and set JAVA_HOME environment variable

### 2. Install Eclipse IDE
- Download Eclipse IDE for Enterprise Java Developers
- From: https://www.eclipse.org/downloads/packages/

## Import Project into Eclipse

### Step 1: Open Eclipse
1. Launch Eclipse IDE
2. Choose or create a workspace

### Step 2: Import Maven Project
1. Go to **File → Import**
2. Select **Maven → Existing Maven Projects**
3. Click **Next**
4. Browse to your project folder: `C:\Users\amutha\Desktop\Weather API`
5. Select the `pom.xml` file
6. Click **Finish**

### Step 3: Wait for Project Build
- Eclipse will automatically download Maven dependencies
- This may take a few minutes on first run
- Check the Progress view for build status

## Configure Project Settings

### Step 1: Verify Java Version
1. Right-click on the project in Package Explorer
2. Select **Properties**
3. Go to **Java Compiler**
4. Ensure **Compiler compliance level** is set to **17**
5. Click **Apply and Close**

### Step 2: Verify Maven Configuration
1. Right-click on the project
2. Select **Maven → Update Project**
3. Check **Force Update of Snapshots/Releases**
4. Click **OK**

## Run the Application

### Method 1: Run as Spring Boot App
1. Right-click on `WeatherApiApplication.java`
2. Select **Run As → Spring Boot App**
3. The application will start and show logs in the Console view

### Method 2: Run as Java Application
1. Right-click on `WeatherApiApplication.java`
2. Select **Run As → Java Application**
3. The application will start

### Method 3: Run via Maven
1. Right-click on the project
2. Select **Run As → Maven build**
3. Enter goal: `spring-boot:run`
4. Click **Run**

## Verify the Application

### Check Console Output
You should see output like:
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.2.0)

2024-01-15 10:30:00.000  INFO 1234 --- [main] c.w.WeatherApiApplication : Starting WeatherApiApplication...
2024-01-15 10:30:00.000  INFO 1234 --- [main] c.w.WeatherApiApplication : Started WeatherApiApplication in 2.5 seconds
```

### Access the Application
1. **Web Interface**: Open browser and go to `http://localhost:8080`
2. **API Endpoints**: Test with Postman or browser
3. **H2 Database**: Go to `http://localhost:8080/h2-console`

## Troubleshooting

### Common Issues:

#### 1. Java Version Issues
- **Problem**: "Java version not supported"
- **Solution**: Ensure Java 17+ is installed and configured in Eclipse

#### 2. Maven Dependencies Not Downloaded
- **Problem**: Red error marks on project
- **Solution**: 
  1. Right-click project → Maven → Update Project
  2. Check "Force Update of Snapshots/Releases"

#### 3. Port Already in Use
- **Problem**: "Port 8080 already in use"
- **Solution**: 
  1. Change port in `application.yml`:
     ```yaml
     server:
       port: 8081
     ```
  2. Or kill the process using port 8080

#### 4. Build Errors
- **Problem**: Compilation errors
- **Solution**:
  1. Project → Clean
  2. Maven → Update Project
  3. Check Java compiler settings

#### 5. Spring Boot App Not Found
- **Problem**: "Spring Boot App" not in Run As menu
- **Solution**:
  1. Install Spring Tools Suite (STS) plugin
  2. Or use "Java Application" instead

## Testing the Application

### 1. Test Web Interface
1. Open browser to `http://localhost:8080`
2. Enter a city (e.g., "London") and country (e.g., "UK")
3. Click "Get Weather"
4. Verify weather data is displayed

### 2. Test API Endpoints
Use Postman or browser to test:
- `POST http://localhost:8080/api/v1/weather`
- `GET http://localhost:8080/api/v1/weather`
- `GET http://localhost:8080/api/v1/weather/health`

### 3. Test Database
1. Go to `http://localhost:8080/h2-console`
2. JDBC URL: `jdbc:h2:mem:weatherdb`
3. Username: `sa`
4. Password: `password`
5. Click Connect

## Debugging

### Enable Debug Logging
Add to `application.yml`:
```yaml
logging:
  level:
    com.weatherapi: DEBUG
    org.springframework.web: DEBUG
```

### Debug Mode
1. Right-click on `WeatherApiApplication.java`
2. Select **Debug As → Spring Boot App**
3. Set breakpoints in your code
4. Use Debug perspective for step-by-step execution

## Useful Eclipse Shortcuts

- **Ctrl + Shift + R**: Open Resource
- **Ctrl + Shift + T**: Open Type
- **F5**: Step Into
- **F6**: Step Over
- **F7**: Step Return
- **F8**: Resume
- **Ctrl + F11**: Run Last Launched Application

## Project Structure in Eclipse

```
Weather API/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/weatherapi/
│   │   │       ├── WeatherApiApplication.java
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── exception/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   └── resources/
│   │       ├── application.yml
│   │       └── static/
│   │           ├── index.html
│   │           ├── css/
│   │           └── js/
│   └── test/
└── pom.xml
```

## Next Steps

After successfully running the application:
1. Explore the web interface at `http://localhost:8080`
2. Test different API endpoints
3. Add new features or modify existing ones
4. Create unit tests
5. Deploy to production environment 