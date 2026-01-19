package WeatherORama.displays;

/**
 * Shared contract for UI display elements in the weather station example. Keeps
 * presentation separate from data update mechanics.
 */
public interface DisplayElement {

    /**
     * Renders the current display state to the chosen output.
     */
    public void displayElement();
}
