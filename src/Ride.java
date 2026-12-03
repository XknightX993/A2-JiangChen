/** A ride runs only when open, staffed, and its queue is non-empty. */
public class Ride extends Attraction implements Inspectable {
    private boolean open = true;
    private boolean inspecting;
    private String lastResult = "Not inspected";
    public Ride(String id, String name, int batchSize) { super(id, name, batchSize); }
    @Override public void runCycle(ParkCounter counter) {
        if (!canRunBase()) { System.out.println(getName() + " cannot run: no operator."); return; }
        if (inspecting || !open) { System.out.println(getName() + " cannot run: closed for inspection."); return; }
        if (getWaitingCount() == 0) { System.out.println(getName() + " cannot run: queue is empty."); return; }
        serveBatch(counter);
    }
    protected void serveBatch(ParkCounter counter) { int served = 0; while (served < getBatchSize() && getWaitingCount() > 0) { Visitor visitor = removeNextVisitor(); recordServedVisitor(visitor); served++; } completeCycle(); counter.add(served); System.out.println(getName() + " completed cycle " + getCycleCount() + " and served " + served + " visitor(s)."); }
    @Override public String getType() { return "Ride"; }
    @Override public void beginInspection() { inspecting = true; open = false; }
    @Override public void recordInspection(String result) { lastResult = result; }
    @Override public void finishInspection() { inspecting = false; open = true; }
    @Override public String getInspectionStatus() { return open ? "Open" : "Closed for inspection"; }
    @Override public String getLastInspectionResult() { return lastResult; }
}
