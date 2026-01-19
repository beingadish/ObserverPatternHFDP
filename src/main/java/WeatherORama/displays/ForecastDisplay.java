package WeatherORama.displays;

import WeatherORama.dataholder.WeatherDataHolder;
import WeatherORama.observercore.Observer;

/**
 * Example observer placeholder for forecasting logic. Included to show how new
 * observers can subscribe without changing the subject.
 */
public class ForecastDisplay implements DisplayElement, Observer<WeatherDataHolder> {

    @Override
    public void displayElement() {
        // Intentionally left for future forecasting visualization.
    }

    /**
     * Receives weather snapshots; extend with trend calculations when needed.
     *
     * @param data immutable data payload from the subject
     */
    @Override
    public void update(WeatherDataHolder data) {
        // Placeholder to demonstrate extensibility of the Observer pattern.
    }
}
