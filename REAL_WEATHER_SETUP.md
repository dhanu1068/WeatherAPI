# Real Weather Data Setup Guide

## 🌤️ Getting Real Weather Data Instead of Simulated Data

Currently, the application shows simulated weather data. To get real weather data like Google, follow these steps:

## Option 1: Use OpenWeatherMap API (Recommended)

### Step 1: Get Free API Key
1. Go to: https://openweathermap.org/api
2. Sign up for a free account
3. Get your API key (it's free for up to 1000 calls/day)

### Step 2: Configure API Key

#### Method A: Environment Variable (Recommended)
1. Set environment variable:
   ```bash
   # Windows
   set OPENWEATHER_API_KEY=your_api_key_here
   
   # Linux/Mac
   export OPENWEATHER_API_KEY=your_api_key_here
   ```

#### Method B: Direct in application.yml
1. Open `src/main/resources/application.yml`
2. Replace the empty key with your actual API key:
   ```yaml
   openweathermap:
     api:
       key: your_actual_api_key_here
   ```

### Step 3: Restart Application
1. Stop the application
2. Start it again
3. Now you'll get real weather data!

## Option 2: Use Other Weather APIs

### WeatherAPI.com
- Sign up at: https://www.weatherapi.com/
- Free tier: 1 million calls/month
- Update the `RealWeatherService.java` to use their API

### AccuWeather API
- Sign up at: https://developer.accuweather.com/
- Free tier: 50 calls/day
- Update the service accordingly

## Option 3: Improve Simulated Data (Quick Fix)

If you don't want to set up API keys, you can improve the simulated data:

### Update the Temperature Generation
In `WeatherService.java`, modify the `generateTemperature` method:

```java
private double generateTemperature(String city) {
    // More realistic temperature generation
    int hash = city.toLowerCase().hashCode();
    double baseTemp = 20.0; // More realistic base temperature
    double variation = (hash % 30) - 15; // ±15°C variation
    return Math.round((baseTemp + variation) * 10.0) / 10.0; // Round to 1 decimal
}
```

## Testing Real Weather Data

### Before (Simulated):
- Bangalore: -22°C (unrealistic)
- London: Random values
- New York: Random values

### After (Real API):
- Bangalore: 25°C (realistic for Bangalore)
- London: Actual current temperature
- New York: Actual current temperature

## API Response Example

Real OpenWeatherMap API response:
```json
{
  "main": {
    "temp": 25.5,
    "feels_like": 26.2,
    "humidity": 65,
    "pressure": 1013
  },
  "wind": {
    "speed": 3.2,
    "deg": 180
  },
  "weather": [
    {
      "main": "Clear",
      "description": "clear sky"
    }
  ]
}
```

## Troubleshooting

### API Key Issues
- **Problem**: "API key not valid"
- **Solution**: Check your API key and ensure it's correctly set

### Rate Limiting
- **Problem**: "Too many requests"
- **Solution**: OpenWeatherMap free tier allows 1000 calls/day

### Network Issues
- **Problem**: "Connection timeout"
- **Solution**: Check internet connection and firewall settings

### Fallback Behavior
- If real API fails, the app automatically falls back to simulated data
- Check console logs for error messages

## Environment Variables (Recommended)

For production, use environment variables:

```bash
# Windows
set OPENWEATHER_API_KEY=your_api_key_here

# Linux/Mac
export OPENWEATHER_API_KEY=your_api_key_here

# Then run the application
mvn spring-boot:run
```

## Security Note

⚠️ **Never commit API keys to version control!**
- Use environment variables
- Or use a secure configuration service
- API keys should be kept private

## Cost Information

### OpenWeatherMap (Recommended)
- **Free Tier**: 1,000 calls/day
- **Paid Plans**: Start at $40/month for 100,000 calls/day
- **Perfect for**: Development and small applications

### WeatherAPI.com
- **Free Tier**: 1,000,000 calls/month
- **Paid Plans**: Start at $4/month
- **Perfect for**: High-traffic applications

## Next Steps

1. Get your OpenWeatherMap API key
2. Set it as environment variable
3. Restart the application
4. Test with real cities
5. Enjoy accurate weather data! 🌤️ 