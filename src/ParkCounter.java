/** Thread-safe park-wide served visitor tally. */
public class ParkCounter {
    private int total;
    public synchronized void add(int amount) { total += amount; }
    public synchronized int getTotal() { return total; }
}
