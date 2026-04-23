package in.scalive.controller;
import in.scalive.dto.WeatherResponse;
import in.scalive.service.WeatherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/weather")
public class WeatherController {

    private static final Logger log = LoggerFactory.getLogger(WeatherController.class);

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }


    @GetMapping("/{city}")
    public ResponseEntity<WeatherResponse> getWeather(@PathVariable String city) {
        log.info("GET /weather/{}", city);

        if (city == null || city.isBlank()) {
            // Defensive check; Spring usually handles this via path matching
            return ResponseEntity.badRequest().build();
        }

        WeatherResponse response = weatherService.getWeatherByCity(city.trim());
        return ResponseEntity.ok(response);
    }
}

