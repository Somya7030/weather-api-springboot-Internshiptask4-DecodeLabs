package in.scalive.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenWeatherMapResponse {

    @JsonProperty("name")
    private String cityName;

    @JsonProperty("main")
    private MainData main;

    @JsonProperty("cod")
    private Object cod;   

    // ──"main" block ────────────────────────────────────────────

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MainData {

        @JsonProperty("temp")
        private double temperature;

        @JsonProperty("humidity")
        private int humidity;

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
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public MainData getMain() {
        return main;
    }

    public void setMain(MainData main) {
        this.main = main;
    }

    public Object getCod() {
        return cod;
    }

    public void setCod(Object cod) {
        this.cod = cod;
    }
}
