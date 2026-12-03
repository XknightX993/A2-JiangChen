import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Text backup and restoration for park attractions. */
public class ParkFileManager {
    private static String safe(String value) { return value.replace("|", "/").replace("\n", " "); }
    public static void save(Park park, String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Attraction attraction : park.getAttractions().values()) {
                Staff staff = attraction.getOperator();
                String staffData = staff == null ? "-" : staff.getId() + "," + safe(staff.getName()) + "," + staff.getAge() + "," + safe(staff.getRole());
                writer.write("A|" + attraction.getType() + "|" + attraction.getId() + "|" + safe(attraction.getName()) + "|" + attraction.getBatchSize() + "|" + staffData);
                writer.newLine();
                for (Visitor visitor : attraction.getWaitingVisitors()) { writer.write("Q|" + attraction.getId() + "|" + visitor.getId() + "|" + safe(visitor.getName()) + "|" + visitor.getAge() + "|" + safe(visitor.getMembershipType())); writer.newLine(); }
                for (Visitor visitor : attraction.getVisitHistory()) { writer.write("H|" + attraction.getId() + "|" + visitor.getId() + "|" + safe(visitor.getName()) + "|" + visitor.getAge() + "|" + safe(visitor.getMembershipType())); writer.newLine(); }
            }
            System.out.println("Park data saved to " + path + ".");
        } catch (IOException exception) { System.out.println("Could not save park data: " + exception.getMessage()); }
    }
    public static Park load(String path) {
        Park park = new Park();
        List<String> visitorLines = new ArrayList<String>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] fields = line.split("\\|", -1);
                    if (fields[0].equals("A") && fields.length == 6) {
                        Attraction attraction;
                        if (fields[1].equals("Ride")) attraction = new Ride(fields[2], fields[3], Integer.parseInt(fields[4]));
                        else if (fields[1].equals("Show")) attraction = new Show(fields[2], fields[3], Integer.parseInt(fields[4]));
                        else throw new IllegalArgumentException("Unknown attraction type");
                        if (!fields[5].equals("-")) { String[] s = fields[5].split(",", -1); attraction.assignOperator(new Staff(s[0], s[1], Integer.parseInt(s[2]), s[3])); }
                        park.registerAttraction(attraction);
                    } else if ((fields[0].equals("Q") || fields[0].equals("H")) && fields.length == 6) visitorLines.add(line);
                    else throw new IllegalArgumentException("Malformed record");
                } catch (RuntimeException exception) { System.out.println("Skipped malformed backup line: " + exception.getMessage()); }
            }
            for (String record : visitorLines) {
                try {
                    String[] fields = record.split("\\|", -1);
                    Attraction attraction = park.getAttractions().get(fields[1]);
                    if (attraction == null) throw new IllegalArgumentException("Attraction record is missing");
                    Visitor visitor = new Visitor(fields[2], fields[3], Integer.parseInt(fields[4]), fields[5]);
                    if (fields[0].equals("Q")) attraction.restoreWaitingVisitor(visitor); else attraction.restoreHistoryVisitor(visitor);
                } catch (RuntimeException exception) { System.out.println("Skipped visitor backup line: " + exception.getMessage()); }
            }
            System.out.println("Park data restored from " + path + ".");
        } catch (IOException exception) { System.out.println("Could not load park data: " + exception.getMessage()); }
        return park;
    }
}
