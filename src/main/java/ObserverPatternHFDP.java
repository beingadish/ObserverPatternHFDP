
import WeatherORama.WeatherData;
import WeatherORama.displays.CurrentConditionsDisplay;

/**
 * Entry point that wires the WeatherData subject with one display observer.
 * Demonstrates the Observer pattern flow from the Head First Design Patterns
 * weather station example.
 */
public class ObserverPatternHFDP {

    /**
     * Boots the demo, registers a display, and mutates weather readings to
     * trigger notifications.
     *
     * @param args ignored; kept for CLI compatibility
     */
    public static void main(String[] args) {
        System.out.println("Welcome to HFDP Observer Pattern Weather App");
        WeatherData weatherData = new WeatherData();
        // AutoDisplay is true by default
        CurrentConditionsDisplay currentConditionsDisplay = new CurrentConditionsDisplay();
        weatherData.registerObserver(currentConditionsDisplay);

        // Now the WeatherORama Data will automatically notify the display when data changes
        weatherData.setHumid(1.2);
        weatherData.setTemp(36.9);
        weatherData.setPressure(1024.0);

        weatherData.setHumid(12.58);
        weatherData.setTemp(567.9);
        weatherData.setPressure(980.4);

        weatherData.setHumid(1.2);
        weatherData.setTemp(36.9);
        weatherData.setPressure(1024.0);
    }
}
