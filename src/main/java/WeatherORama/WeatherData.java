package WeatherORama;

import java.util.ArrayList;
import java.util.List;

import WeatherORama.dataholder.WeatherDataHolder;
import WeatherORama.observercore.Observer;
import WeatherORama.observercore.Subject;

/**
 * Concrete {@link Subject} that models the weather station data source. Holds
 * the latest readings and pushes immutable snapshots to observers on change.
 */
public class WeatherData implements Subject<WeatherDataHolder> {

    private Double temp;
    private Double humid;
    private Double pressure;

    /**
     * Track registered observers interested in weather updates.
     */
    List<Observer<WeatherDataHolder>> subscribers;

    public WeatherData() {
        this.temp = 0.0;
        this.humid = 0.0;
        this.pressure = 0.0;
        this.subscribers = new ArrayList<>();
    }

    /**
     * Builds a data snapshot and notifies every observer. Called internally
     * whenever a single reading changes to keep subscribers consistent.
     */
    public void measurementChanged() {
        notifyChange(new WeatherDataHolder(getTemp(), getHumid(), getPressure()));
    }

    public Double getTemp() {
        return temp;
    }

    /**
     * Updates temperature and triggers a notification cycle.
     *
     * @param temp latest temperature reading in Celsius
     */
    public void setTemp(Double temp) {
        this.temp = temp;
        measurementChanged();
    }

    public Double getHumid() {
        return humid;
    }

    /**
     * Updates humidity and triggers a notification cycle.
     *
     * @param humid latest humidity reading in percentage
     */
    public void setHumid(Double humid) {
        this.humid = humid;
        measurementChanged();
    }

    public Double getPressure() {
        return pressure;
    }

    /**
     * Updates pressure and triggers a notification cycle.
     *
     * @param pressure latest pressure reading in hPa
     */
    public void setPressure(Double pressure) {
        this.pressure = pressure;
        measurementChanged();
    }

    @Override
    public void registerObserver(Observer<WeatherDataHolder> observer) {
        this.subscribers.add(observer);
    }

    @Override
    public Boolean removeObserver(Observer<WeatherDataHolder> observer) {
        return this.subscribers.remove(observer);
    }

    /**
     * Pushes the supplied data snapshot to each observer. Keeps iteration
     * straightforward to highlight the core Observer pattern flow.
     *
     * @param data immutable data transfer object containing current readings
     */
    @Override
    public void notifyChange(WeatherDataHolder data) {
        for (Observer<WeatherDataHolder> obs : subscribers) {
            obs.update(data);
        }
    }
}
