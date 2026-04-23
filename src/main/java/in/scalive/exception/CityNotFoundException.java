package in.scalive.exception;


public class CityNotFoundException extends RuntimeException {

    public CityNotFoundException(String city) {
        super("City not found: '" + city + "'. Please check the city name and try again.");
    }
}
