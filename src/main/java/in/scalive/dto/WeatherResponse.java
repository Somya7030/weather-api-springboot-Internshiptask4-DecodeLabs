package in.scalive.dto;
import com.fasterxml.jackson.annotation.JsonProperty;

public class WeatherResponse {

    @JsonProperty("city")
    private String city;

    @JsonProperty("temperature")
    private double temperature;

    @JsonProperty("humidity")
    private int humidity;

    // ── Constructors ──────────────────────────────────────────────────────────

    public WeatherResponse() {}

    public WeatherResponse(String city, double temperature, int humidity) {
        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    @Override
    public String toString() {
        return "WeatherResponse{city='" + city + "', temperature=" + temperature + ", humidity=" + humidity + "}";
    }
}

