# 🌦️ Weather API Backend (Spring Boot)

A REST API built using Spring Boot that provides real-time weather data for any city.

## 🚀 Features
- Fetch weather by city name
- Dynamic city support (Mumbai, London, etc.)
- Uses Open-Meteo API (no API key required)
- Geocoding integration (city → latitude/longitude)
- Clean JSON response

## 🛠️ Tech Stack
- Java
- Spring Boot
- WebClient
- REST APIs

## 📌 API Endpoint
GET /weather/{city}

### Example
http://localhost:8080/weather/Mumbai

### Sample Response
```json
{
  "city": "Mumbai",
  "temperature": 30.0,
  "humidity": 0
}
```
💡 Learnings
```
API integration using WebClient
Handling external APIs
Dynamic backend design
```
