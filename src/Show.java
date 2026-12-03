/** A show runs whenever staffed, including to an empty audience. */
public class Show extends Attraction {
    public Show(String id, String name, int batchSize) { super(id, name, batchSize); }
    @Override public void runCycle(ParkCounter counter) {
        if (!canRunBase()) { System.out.println(getName() + " cannot run: no operator."); return; }
        int served = 0;
        while (served < getBatchSize() && getWaitingCount() > 0) { Visitor visitor = removeNextVisitor(); recordServedVisitor(visitor); served++; }
        completeCycle();
        counter.add(served);
        System.out.println(getName() + " performance " + getCycleCount() + " completed; audience served: " + served + ".");
    }
    @Override public String getType() { return "Show"; }
}
