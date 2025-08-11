@echo off
echo ========================================
echo Weather API - Eclipse Quick Start Guide
echo ========================================
echo.
echo Follow these steps to run the project in Eclipse:
echo.
echo 1. OPEN ECLIPSE
echo    - Launch Eclipse IDE
echo    - Choose or create a workspace
echo.
echo 2. IMPORT PROJECT
echo    - Go to File → Import
echo    - Select Maven → Existing Maven Projects
echo    - Browse to: C:\Users\amutha\Desktop\Weather API
echo    - Select pom.xml and click Finish
echo.
echo 3. WAIT FOR BUILD
echo    - Eclipse will download Maven dependencies
echo    - This may take a few minutes
echo.
echo 4. RUN THE APPLICATION
echo    - Right-click on WeatherApiApplication.java
echo    - Select Run As → Spring Boot App
echo    - OR Run As → Java Application
echo.
echo 5. ACCESS THE APPLICATION
echo    - Web Interface: http://localhost:8080
echo    - API Health: http://localhost:8080/api/v1/weather/health
echo    - H2 Database: http://localhost:8080/h2-console
echo.
echo 6. TEST THE APPLICATION
echo    - Open browser to http://localhost:8080
echo    - Enter a city (e.g., "London") and country (e.g., "UK")
echo    - Click "Get Weather" to see the results
echo.
echo TROUBLESHOOTING:
echo - If you see errors, right-click project → Maven → Update Project
echo - If port 8080 is busy, change port in application.yml
echo - If Spring Boot App not found, use Java Application instead
echo.
echo For detailed instructions, see ECLIPSE_SETUP.md
echo.
pause 