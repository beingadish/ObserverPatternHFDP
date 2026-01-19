package WeatherORama.displays;

import WeatherORama.dataholder.WeatherDataHolder;
import WeatherORama.observercore.Observer;

/**
 * Concrete observer that prints the latest readings in a single line.
 * Implements {@link DisplayElement} to separate rendering from data updates.
 */

public class CurrentConditionsDisplay implements DisplayElement, Observer<WeatherDataHolder> {

    private Double currentTemperature;
    private Double currentHumidity;
    private Double currentPressure;

    Boolean autoShowDisplay = true;

    public CurrentConditionsDisplay() {
    }

    /**
     * Allows toggling console output, useful for tests or headless runs.
     * @param autoShowDisplay true to print on every update
     */
    public CurrentConditionsDisplay(Boolean autoShowDisplay) {
        this.autoShowDisplay = autoShowDisplay;
    }

    @Override
    public void displayElement() {
        System.out.println(this);
    }

    /**
     * Receives the latest weather snapshot, stores it, and prints if enabled.
     * @param data immutable data payload from the subject
     */
    @Override
    public void update(WeatherDataHolder data) {
        setCurrentTemperature(data.getTemp());
        setCurrentHumidity(data.getHumid());
        setCurrentPressure(data.getPressure());
        if (autoShowDisplay) {
            displayElement();
        }
    }

    @Override
    public String toString() {
        return "CurrentConditionsDisplay : " + "Temperature = " + currentTemperature + " Celsius, Humidity = " + currentHumidity + "%, Pressure = " + currentPressure + "hPa";
    }

    public void setCurrentTemperature(Double currentTemperature) {
        this.currentTemperature = currentTemperature;
    }

    public void setCurrentHumidity(Double currentHumidity) {
        this.currentHumidity = currentHumidity;
    }

    public void setCurrentPressure(Double currentPressure) {
        this.currentPressure = currentPressure;
    }

    public void setAutoShowDisplay(Boolean autoShowDisplay) {
        this.autoShowDisplay = autoShowDisplay;
    }
}
