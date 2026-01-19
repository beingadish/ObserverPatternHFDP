package WeatherORama.dataholder;

/**
 * Immutable-style transfer object that carries a snapshot of weather readings
 * to observers. Separates the push payload from the mutable state inside the
 * subject.
 */
public class WeatherDataHolder {

    private Double temp;
    private Double humid;
    private Double pressure;

    public WeatherDataHolder(Double temp, Double humid, Double pressure) {
        this.temp = temp;
        this.humid = humid;
        this.pressure = pressure;
    }

    public Double getTemp() {
        return temp;
    }

    public void setTemp(Double temp) {
        this.temp = temp;
    }

    public Double getHumid() {
        return humid;
    }

    public void setHumid(Double humid) {
        this.humid = humid;
    }

    public Double getPressure() {
        return pressure;
    }

    public void setPressure(Double pressure) {
        this.pressure = pressure;
    }
}
