package WeatherORama.displays;

import WeatherORama.dataholder.WeatherDataHolder;
import WeatherORama.observercore.Observer;

/**
 * Example observer placeholder for aggregating weather statistics over time.
 * Illustrates how additional displays can be attached without modifying the
 * subject.
 */
public class StatisticsDisplay implements DisplayElement, Observer<WeatherDataHolder> {

    @Override
    public void displayElement() {
        // Intentionally left for future statistical reporting.
    }

    /**
     * Receives updates from the subject; extend with aggregation logic as
     * needed.
     *
     * @param data immutable data payload from the subject
     */
    @Override
    public void update(WeatherDataHolder data) {
        // Placeholder to demonstrate extensibility of the Observer pattern.
    }
}
