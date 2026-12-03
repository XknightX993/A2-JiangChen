import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/** Runs the eight-part Assessment 2 demonstration. */
public class AssignmentTwo {
    public static void main(String[] args) {
        System.out.println("Theme park management system - Assessment 2");
        // Part 1: People and age ordering
        Staff staff = new Staff("1001", "Alex Chen", 32, "Ride Operator");
        Visitor visitorA = new Visitor("2001", "Mia Lin", 20, "Gold");
        Visitor visitorB = new Visitor("2002", "Noah Wu", 12, "Standard");
        Visitor visitorC = new Visitor("2003", "Ava Chen", 35, "Standard");
        System.out.println(staff);
        ArrayList<Visitor> ageOrder = new ArrayList<Visitor>();
        ageOrder.add(visitorA);
        ageOrder.add(visitorB);
        ageOrder.add(visitorC);
        Collections.sort(ageOrder);
        System.out.println("Visitors ordered by age:");
        for (Visitor visitor : ageOrder) System.out.println(visitor);

        // Part 2: Attraction types and inspection
        Ride ride = new Ride("3001", "Sky Rocket", 2);
        Show show = new Show("3002", "Starlight Show", 3);
        Toilet toilet = new Toilet("4001", "North Plaza");
        ride.assignOperator(staff);
        show.assignOperator(staff);
        ride.removeOperator();
        ride.assignOperator(staff);
        staff.performInspection(ride, "Safety restraints passed");
        staff.performInspection(toilet, "Clean and operational");

        // Part 3: FIFO waiting line
        ride.addVisitor(visitorA);
        ride.addVisitor(visitorB);
        ride.addVisitor(visitorC);
        ride.displayWaitingLine();
        ride.removeNextVisitor();
        ride.displayWaitingLine();
        ride.addVisitor(visitorA);

        // Part 4: Visit history and alternate orderings
        ride.recordServedVisitor(visitorA);
        ride.recordServedVisitor(visitorB);
        System.out.println("Has served visitor A: " + ride.hasServed(visitorA));
        System.out.println("History count: " + ride.getVisitorCount());
        ride.displayVisitHistory();
        ride.displayHistoryByAge();
        ride.displayHistoryByNameAndMembership();

        // Part 5: Ride and show cycles
        ParkCounter cycleCounter = new ParkCounter();
        ride.runCycle(cycleCounter);
        show.runCycle(cycleCounter);
        ride.displayWaitingLine();
        ride.displayVisitHistory();
        System.out.println("Ride cycle count: " + ride.getCycleCount());
        Ride emptyRide = new Ride("3003", "River Ride", 2);
        emptyRide.assignOperator(staff);
        emptyRide.runCycle(cycleCounter);
        staff.performInspection(emptyRide, "Routine inspection passed");
        emptyRide.addVisitor(visitorC);
        emptyRide.beginInspection();
        emptyRide.runCycle(cycleCounter);
        emptyRide.finishInspection();
        Show emptyShow = new Show("3004", "Late Show", 2);
        emptyShow.assignOperator(staff);
        emptyShow.runCycle(cycleCounter);

        // Part 6: Park registration, lookup, and counts
        Park park = new Park();
        park.registerAttraction(ride);
        park.registerAttraction(show);
        park.registerAttraction(emptyRide);
        park.findAttraction("3001");
        park.displayAttractionVisitorCounts();
        System.out.println("Distinct visitors served in park: " + park.getDistinctVisitorCount());

        // Part 7: Save, restore, and failure handling
        String backupPath = "park-backup.txt";
        ParkFileManager.save(park, backupPath);
        Park restoredPark = ParkFileManager.load(backupPath);
        restoredPark.displayAttractionVisitorCounts();
        ParkFileManager.load("missing-park-backup.txt");

        // Part 8: Concurrent attraction cycles and shared total
        Ride concurrentRide = new Ride("5001", "Comet Coaster", 2);
        Show concurrentShow = new Show("5002", "Evening Parade", 2);
        concurrentRide.assignOperator(staff);
        concurrentShow.assignOperator(staff);
        concurrentRide.addVisitor(visitorA);
        concurrentRide.addVisitor(visitorB);
        concurrentShow.addVisitor(visitorB);
        concurrentShow.addVisitor(visitorC);
        ParkCounter parkCounter = new ParkCounter();
        ExecutorService pool = Executors.newFixedThreadPool(2);
        pool.submit(() -> concurrentRide.runCycle(parkCounter));
        pool.submit(() -> concurrentShow.runCycle(parkCounter));
        pool.shutdown();
        try { if (!pool.awaitTermination(10, TimeUnit.SECONDS)) System.out.println("Attraction tasks did not finish in time."); }
        catch (InterruptedException exception) { Thread.currentThread().interrupt(); System.out.println("Waiting for attraction tasks was interrupted."); }
        System.out.println("Park-wide visitors served concurrently: " + parkCounter.getTotal());
    }
}
