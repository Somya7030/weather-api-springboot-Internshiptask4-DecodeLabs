package in.scalive.service;
import in.scalive.dto.OpenWeatherMapResponse;
import in.scalive.dto.WeatherResponse;
import in.scalive.exception.CityNotFoundException;
import in.scalive.exception.WeatherApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;
import java.util.concurrent.TimeoutException;

@Service
public class WeatherService {

    private static final Logger log = LoggerFactory.getLogger(WeatherService.class);

    private final WebClient weatherWebClient;

    
    private String apiKey;

    public WeatherService(WebClient weatherWebClient) {
        this.weatherWebClient = weatherWebClient;
    }
   
    public WeatherResponse getWeatherByCity(String city) {

        try {
            // 🔹 Step 1: Get lat/long from city
            String geoResponse = weatherWebClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .scheme("https")
                            .host("geocoding-api.open-meteo.com")
                            .path("/search")
                            .queryParam("name", city)
                            .queryParam("count", 1)
                            .build()
                    )
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            org.json.JSONObject geoJson = new org.json.JSONObject(geoResponse);
            org.json.JSONArray results = geoJson.getJSONArray("results");

            if (results.isEmpty()) {
                throw new CityNotFoundException(city);
            }

            org.json.JSONObject location = results.getJSONObject(0);
            double lat = location.getDouble("latitude");
            double lon = location.getDouble("longitude");

            // 🔹 Step 2: Get weather using lat/long
            String weatherResponse = weatherWebClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/forecast")
                            .queryParam("latitude", lat)
                            .queryParam("longitude", lon)
                            .queryParam("current_weather", true)
                            .build()
                    )
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            org.json.JSONObject weatherJson = new org.json.JSONObject(weatherResponse);
            org.json.JSONObject current = weatherJson.getJSONObject("current_weather");

            double temperature = current.getDouble("temperature");

            return new WeatherResponse(city, temperature, 0);

        } catch (Exception e) {
            throw new WeatherApiException("Error fetching weather: " + e.getMessage());
        }
    }   

    // ── Private helpers ───────────────────────────────────────────────────────
    private WeatherResponse mapToWeatherResponse(OpenWeatherMapResponse raw) {
        String cityName = raw.getCityName();
        double temperature = Math.round(raw.getMain().getTemperature() * 10.0) / 10.0; // 1 decimal place
        int humidity = raw.getMain().getHumidity();
        return new WeatherResponse(cityName, temperature, humidity);
    }
}

