package WeatherORama.observercore;

/**
 * Contract for parties that want to receive updates from a {@link Subject}.
 * Implementors decide how to react to the pushed data snapshot.
 *
 * @param <T> type of the payload sent by the subject
 */
public interface Observer<T> {

    /**
     * Called by the subject whenever a change occurs.
     *
     * @param data latest data shared by the subject
     */
    public void update(T data);
}
