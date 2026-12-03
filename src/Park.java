import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** Coordinates the park attractions. */
public class Park {
    private final Map<String, Attraction> attractions = new HashMap<String, Attraction>();
    public void registerAttraction(Attraction attraction) { if (attraction == null) { System.out.println("Cannot register null attraction."); return; } attractions.put(attraction.getId(), attraction); System.out.println("Registered " + attraction.getName() + " (" + attraction.getId() + ")."); }
    public Attraction findAttraction(String id) { Attraction attraction = attractions.get(id); System.out.println(attraction == null ? "No attraction found for ID " + id + "." : "Found " + attraction.getName() + "."); return attraction; }
    public Map<String, Attraction> getAttractions() { return new HashMap<String, Attraction>(attractions); }
    public int getDistinctVisitorCount() { Set<Visitor> visitors = new HashSet<Visitor>(); for (Attraction attraction : attractions.values()) visitors.addAll(attraction.getVisitHistory()); return visitors.size(); }
    public void displayAttractionVisitorCounts() { for (Attraction attraction : attractions.values()) System.out.println(attraction.getName() + " served " + attraction.getVisitorCount() + " distinct visitor(s)."); }
}
