package WeatherORama.observercore;

/**
 * Core subject contract in the Observer pattern. Manages subscriptions and
 * coordinates change notifications.
 *
 * @param <T> type of data payload pushed to observers
 */
public interface Subject<T> {

    /**
     * Registers an observer to receive updates.
     *
     * @param observer consumer of subject updates
     */
    public void registerObserver(Observer<T> observer);

    /**
     * Removes an observer when it no longer wishes to receive updates.
     *
     * @param observer observer to remove
     * @return true if removal occurred
     */
    public Boolean removeObserver(Observer<T> observer);

    /**
     * Pushes the latest data to all registered observers.
     *
     * @param data snapshot representing the current subject state
     */
    public void notifyChange(T data);
}
