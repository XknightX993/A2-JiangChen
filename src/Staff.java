import java.util.Objects;

/** Park staff member. */
public class Staff {
    private final String id;
    private final String name;
    private final int age;
    private final String role;

    public Staff(String id, String name, int age, String role) {
        if (id == null || !id.matches("[0-9]+")) throw new IllegalArgumentException("Staff ID must be numeric.");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Staff name is required.");
        if (age < 16 || age > 100) throw new IllegalArgumentException("Staff age is invalid.");
        if (role == null || role.trim().isEmpty()) throw new IllegalArgumentException("Staff role is required.");
        this.id = id;
        this.name = name.trim();
        this.age = age;
        this.role = role.trim();
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getRole() { return role; }
    public void performInspection(Inspectable item, String outcome) {
        item.beginInspection();
        System.out.println(name + " begins inspection. Status: " + item.getInspectionStatus());
        item.recordInspection(outcome);
        item.finishInspection();
        System.out.println(name + " completed inspection. Result: " + item.getLastInspectionResult());
    }
    @Override public String toString() { return "Staff [ID=" + id + ", name=" + name + ", age=" + age + ", role=" + role + "]"; }
    @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Staff)) return false; Staff staff = (Staff) other; return id.equals(staff.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
