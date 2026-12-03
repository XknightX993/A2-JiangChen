/** An inspectable park facility that is not an attraction. */
public class Toilet implements Inspectable {
    private final String id;
    private final String location;
    private boolean open = true;
    private String lastResult = "Not inspected";
    public Toilet(String id, String location) { if (id == null || !id.matches("[0-9]+")) throw new IllegalArgumentException("Toilet ID must be numeric."); this.id = id; this.location = location; }
    @Override public void beginInspection() { open = false; }
    @Override public void recordInspection(String result) { lastResult = result; }
    @Override public void finishInspection() { open = true; }
    @Override public String getInspectionStatus() { return open ? "Open" : "Closed for inspection"; }
    @Override public String getLastInspectionResult() { return lastResult; }
    @Override public String toString() { return "Toilet [ID=" + id + ", location=" + location + ", status=" + getInspectionStatus() + "]"; }
}
