package in.scalive.exception;

/**
 * Thrown when the external Weather API is unavailable or returns an unexpected error.
 * Maps to HTTP 503 Service Unavailable.
 */
public class WeatherApiException extends RuntimeException {

    public WeatherApiException(String message) {
        super(message);
    }

    public WeatherApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
