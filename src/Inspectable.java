/** Contract for park items that staff can inspect. */
public interface Inspectable {
    void beginInspection();
    void recordInspection(String result);
    void finishInspection();
    String getInspectionStatus();
    String getLastInspectionResult();
}
