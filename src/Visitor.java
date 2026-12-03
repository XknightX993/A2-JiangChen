import java.util.Objects;

/** Park visitor, ordered naturally by age. */
public class Visitor implements Comparable<Visitor> {
    private final String id;
    private final String name;
    private final int age;
    private final String membershipType;
    public Visitor(String id, String name, int age, String membershipType) {
        if (id == null || !id.matches("[0-9]+")) throw new IllegalArgumentException("Visitor ID must be numeric.");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Visitor name is required.");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Visitor age is invalid.");
        if (membershipType == null || membershipType.trim().isEmpty()) throw new IllegalArgumentException("Membership type is required.");
        this.id = id;
        this.name = name.trim();
        this.age = age;
        this.membershipType = membershipType.trim();
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getMembershipType() { return membershipType; }
    @Override public int compareTo(Visitor other) { int result = Integer.compare(age, other.age); if (result == 0) result = id.compareTo(other.id); return result; }
    @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Visitor)) return false; Visitor visitor = (Visitor) other; return id.equals(visitor.id); }
    @Override public int hashCode() { return Objects.hash(id); }
    @Override public String toString() { return "Visitor [ID=" + id + ", name=" + name + ", age=" + age + ", membership=" + membershipType + "]"; }
}
