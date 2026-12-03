import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;

/** Shared attraction data and visitor-serving behaviour. */
public abstract class Attraction {
    private final String id;
    private final String name;
    private final int batchSize;
    private Staff operator;
    private final Queue<Visitor> waitingLine;
    private final ArrayList<Visitor> visitHistory;
    private int cycleCount;
    protected Attraction(String id, String name, int batchSize) {
        if (id == null || !id.matches("[0-9]+")) throw new IllegalArgumentException("Attraction ID must be numeric.");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Attraction name is required.");
        if (batchSize < 1) throw new IllegalArgumentException("Batch size must be positive.");
        this.id = id;
        this.name = name.trim();
        this.batchSize = batchSize;
        this.waitingLine = new ArrayDeque<Visitor>();
        this.visitHistory = new ArrayList<Visitor>();
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public int getBatchSize() { return batchSize; }
    public Staff getOperator() { return operator; }
    public int getCycleCount() { return cycleCount; }
    public void assignOperator(Staff staff) { operator = staff; System.out.println(name + " assigned operator " + staff.getName() + "."); }
    public void removeOperator() { if (operator == null) { System.out.println(name + " has no operator to remove."); return; } System.out.println("Removed operator " + operator.getName() + " from " + name + "."); operator = null; }
    public void addVisitor(Visitor visitor) { if (visitor == null) { System.out.println("Cannot add a null visitor."); return; } waitingLine.add(visitor); System.out.println(visitor.getName() + " joined " + name + " queue."); }
    public Visitor removeNextVisitor() { Visitor visitor = waitingLine.poll(); if (visitor == null) System.out.println(name + " queue is empty."); else System.out.println(visitor.getName() + " is next from " + name + " queue."); return visitor; }
    public void displayWaitingLine() { System.out.println("Waiting line for " + name + " (" + waitingLine.size() + "):"); for (Visitor visitor : waitingLine) System.out.println("  " + visitor); }
    public void recordServedVisitor(Visitor visitor) { if (visitor != null && !visitHistory.contains(visitor)) visitHistory.add(visitor); }
    public boolean hasServed(Visitor visitor) { return visitHistory.contains(visitor); }
    public int getVisitorCount() { return visitHistory.size(); }
    public List<Visitor> getVisitHistory() { return Collections.unmodifiableList(new ArrayList<Visitor>(visitHistory)); }
    public void displayVisitHistory() { System.out.println("Visit history for " + name + ":"); for (Visitor visitor : visitHistory) System.out.println("  " + visitor); }
    public void displayHistoryByAge() { ArrayList<Visitor> copy = new ArrayList<Visitor>(visitHistory); Collections.sort(copy); System.out.println("History by age for " + name + ":"); for (Visitor visitor : copy) System.out.println("  " + visitor); }
    public void displayHistoryByNameAndMembership() { ArrayList<Visitor> copy = new ArrayList<Visitor>(visitHistory); Collections.sort(copy, new Comparator<Visitor>() { @Override public int compare(Visitor a, Visitor b) { int result = a.getName().compareToIgnoreCase(b.getName()); if (result == 0) result = a.getMembershipType().compareToIgnoreCase(b.getMembershipType()); return result; } }); System.out.println("History by name and membership for " + name + ":"); for (Visitor visitor : copy) System.out.println("  " + visitor); }
    public int getWaitingCount() { return waitingLine.size(); }
    public List<Visitor> getWaitingVisitors() { return new ArrayList<Visitor>(waitingLine); }
    public void restoreWaitingVisitor(Visitor visitor) { waitingLine.add(visitor); }
    public void restoreHistoryVisitor(Visitor visitor) { recordServedVisitor(visitor); }
    protected Staff requireOperator() { return operator; }
    protected boolean canRunBase() { return operator != null; }
    protected void completeCycle() { cycleCount++; }
    public abstract void runCycle(ParkCounter counter);
    public abstract String getType();
    @Override public String toString() { return getType() + " [ID=" + id + ", name=" + name + ", operator=" + (operator == null ? "none" : operator.getName()) + ", batch=" + batchSize + ", cycles=" + cycleCount + "]"; }
}
