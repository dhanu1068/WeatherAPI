// API Base URL
const API_BASE_URL = '/api/v1/weather';

// Global variables
let currentWeatherId = null;

// DOM Elements
const weatherForm = document.getElementById('weatherForm');
const weatherSection = document.getElementById('weatherSection');
const weatherGrid = document.getElementById('weatherGrid');
const loadingSpinner = document.getElementById('loadingSpinner');
const errorModal = document.getElementById('errorModal');
const errorMessage = document.getElementById('errorMessage');

// Event Listeners
document.addEventListener('DOMContentLoaded', function() {
    // Load all weather data on page load
    loadAllWeather();
    
    // Form submission
    weatherForm.addEventListener('submit', handleWeatherSearch);
    
    // Modal close functionality
    const closeBtn = document.querySelector('.close');
    closeBtn.addEventListener('click', closeErrorModal);
    
    // Close modal when clicking outside
    window.addEventListener('click', function(event) {
        if (event.target === errorModal) {
            closeErrorModal();
        }
    });
});

// Handle weather search form submission
async function handleWeatherSearch(event) {
    event.preventDefault();
    
    const formData = new FormData(weatherForm);
    const city = formData.get('city');
    const country = formData.get('country');
    
    if (!city || !country) {
        showError('Please enter both city and country');
        return;
    }
    
    await getWeatherData(city, country);
}

// Get weather data for a specific city
async function getWeatherData(city, country) {
    showLoading();
    
    try {
        const response = await fetch(API_BASE_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ city, country })
        });
        
        if (!response.ok) {
            const errorData = await response.json();
            throw new Error(errorData.message || 'Failed to get weather data');
        }
        
        const weatherData = await response.json();
        displayWeatherData(weatherData);
        await loadAllWeather(); // Refresh the grid
        
    } catch (error) {
        showError(error.message);
    } finally {
        hideLoading();
    }
}

// Display weather data in the main section
function displayWeatherData(weatherData) {
    currentWeatherId = weatherData.id;
    
    // Update weather section
    document.getElementById('weatherCity').textContent = `${weatherData.city}, ${weatherData.country}`;
    document.getElementById('weatherIcon').textContent = weatherData.icon;
    document.getElementById('temperature').textContent = `${weatherData.temperature}°C`;
    document.getElementById('description').textContent = weatherData.description;
    document.getElementById('feelsLike').textContent = `${weatherData.feelsLike}°C`;
    document.getElementById('humidity').textContent = `${weatherData.humidity}%`;
    document.getElementById('pressure').textContent = `${weatherData.pressure} hPa`;
    document.getElementById('windSpeed').textContent = `${weatherData.windSpeed} m/s`;
    document.getElementById('windDirection').textContent = weatherData.windDirection;
    
    // Show weather section
    weatherSection.style.display = 'block';
    
    // Scroll to weather section
    weatherSection.scrollIntoView({ behavior: 'smooth' });
}

// Load all weather data
async function loadAllWeather() {
    showLoading();
    
    try {
        const response = await fetch(API_BASE_URL);
        
        if (!response.ok) {
            throw new Error('Failed to load weather data');
        }
        
        const weatherDataList = await response.json();
        displayWeatherGrid(weatherDataList);
        
    } catch (error) {
        showError(error.message);
    } finally {
        hideLoading();
    }
}

// Display weather data in grid
function displayWeatherGrid(weatherDataList) {
    weatherGrid.innerHTML = '';
    
    if (weatherDataList.length === 0) {
        weatherGrid.innerHTML = '<p style="color: white; text-align: center; grid-column: 1/-1;">No weather data available</p>';
        return;
    }
    
    weatherDataList.forEach(weatherData => {
        const weatherCard = createWeatherCard(weatherData);
        weatherGrid.appendChild(weatherCard);
    });
}

// Create weather card element
function createWeatherCard(weatherData) {
    const card = document.createElement('div');
    card.className = 'weather-grid-item';
    
    card.innerHTML = `
        <div class="weather-grid-header">
            <h3>${weatherData.city}, ${weatherData.country}</h3>
            <div class="weather-grid-icon">${weatherData.icon}</div>
        </div>
        <div class="weather-grid-temp">${weatherData.temperature}°C</div>
        <div class="weather-grid-stats">
            <div>Humidity: ${weatherData.humidity}%</div>
            <div>Pressure: ${weatherData.pressure} hPa</div>
            <div>Wind: ${weatherData.windSpeed} m/s</div>
            <div>Direction: ${weatherData.windDirection}</div>
        </div>
        <div style="margin-top: 15px; text-align: center;">
            <button class="btn btn-secondary" onclick="viewWeatherDetails(${weatherData.id})">
                <i class="fas fa-eye"></i> View Details
            </button>
        </div>
    `;
    
    return card;
}

// View weather details
async function viewWeatherDetails(id) {
    showLoading();
    
    try {
        const response = await fetch(`${API_BASE_URL}/${id}`);
        
        if (!response.ok) {
            throw new Error('Failed to load weather details');
        }
        
        const weatherData = await response.json();
        displayWeatherData(weatherData);
        
    } catch (error) {
        showError(error.message);
    } finally {
        hideLoading();
    }
}

// Update current weather data
async function updateWeather() {
    if (!currentWeatherId) {
        showError('No weather data selected');
        return;
    }
    
    const city = document.getElementById('city').value;
    const country = document.getElementById('country').value;
    
    if (!city || !country) {
        showError('Please enter both city and country');
        return;
    }
    
    showLoading();
    
    try {
        const response = await fetch(API_BASE_URL, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ city, country })
        });
        
        if (!response.ok) {
            const errorData = await response.json();
            throw new Error(errorData.message || 'Failed to update weather data');
        }
        
        const weatherData = await response.json();
        displayWeatherData(weatherData);
        await loadAllWeather(); // Refresh the grid
        
    } catch (error) {
        showError(error.message);
    } finally {
        hideLoading();
    }
}

// Delete weather data
async function deleteWeather() {
    if (!currentWeatherId) {
        showError('No weather data selected');
        return;
    }
    
    if (!confirm('Are you sure you want to delete this weather data?')) {
        return;
    }
    
    showLoading();
    
    try {
        const response = await fetch(`${API_BASE_URL}/${currentWeatherId}`, {
            method: 'DELETE'
        });
        
        if (!response.ok) {
            throw new Error('Failed to delete weather data');
        }
        
        // Hide weather section
        weatherSection.style.display = 'none';
        currentWeatherId = null;
        
        // Refresh the grid
        await loadAllWeather();
        
    } catch (error) {
        showError(error.message);
    } finally {
        hideLoading();
    }
}

// Search by city
async function searchByCity() {
    const city = document.getElementById('searchCity').value.trim();
    
    if (!city) {
        showError('Please enter a city name');
        return;
    }
    
    showLoading();
    
    try {
        const response = await fetch(`${API_BASE_URL}/city/${encodeURIComponent(city)}`);
        
        if (!response.ok) {
            throw new Error('Failed to search by city');
        }
        
        const weatherDataList = await response.json();
        displayWeatherGrid(weatherDataList);
        
    } catch (error) {
        showError(error.message);
    } finally {
        hideLoading();
    }
}

// Search by country
async function searchByCountry() {
    const country = document.getElementById('searchCountry').value.trim();
    
    if (!country) {
        showError('Please enter a country code');
        return;
    }
    
    showLoading();
    
    try {
        const response = await fetch(`${API_BASE_URL}/country/${encodeURIComponent(country)}`);
        
        if (!response.ok) {
            throw new Error('Failed to search by country');
        }
        
        const weatherDataList = await response.json();
        displayWeatherGrid(weatherDataList);
        
    } catch (error) {
        showError(error.message);
    } finally {
        hideLoading();
    }
}

// Search by temperature range
async function searchByTemperature() {
    const minTemp = document.getElementById('minTemp').value;
    const maxTemp = document.getElementById('maxTemp').value;
    
    if (!minTemp || !maxTemp) {
        showError('Please enter both minimum and maximum temperature');
        return;
    }
    
    if (parseFloat(minTemp) > parseFloat(maxTemp)) {
        showError('Minimum temperature cannot be greater than maximum temperature');
        return;
    }
    
    showLoading();
    
    try {
        const response = await fetch(`${API_BASE_URL}/temperature?minTemp=${minTemp}&maxTemp=${maxTemp}`);
        
        if (!response.ok) {
            throw new Error('Failed to search by temperature range');
        }
        
        const weatherDataList = await response.json();
        displayWeatherGrid(weatherDataList);
        
    } catch (error) {
        showError(error.message);
    } finally {
        hideLoading();
    }
}

// Utility functions
function showLoading() {
    loadingSpinner.style.display = 'flex';
}

function hideLoading() {
    loadingSpinner.style.display = 'none';
}

function showError(message) {
    errorMessage.textContent = message;
    errorModal.style.display = 'flex';
}

function closeErrorModal() {
    errorModal.style.display = 'none';
}

// Health check function
async function checkHealth() {
    try {
        const response = await fetch(`${API_BASE_URL}/health`);
        if (response.ok) {
            console.log('API is healthy');
        } else {
            console.error('API health check failed');
        }
    } catch (error) {
        console.error('Health check error:', error);
    }
}

// Perform health check on page load
checkHealth(); 