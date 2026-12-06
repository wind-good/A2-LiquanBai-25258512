/**
 * Represents a visitor in the theme park.
 * A visitor has a ticket type and an entry time period.
 */
public class Visitor extends Person implements Comparable<Visitor> {

    private String ticketType;
    private String entryTime;

    /**
     * Creates a visitor with full details.
     */
    public Visitor(String id, String name, int age, String gender,
                   String ticketType, String entryTime) {
        super(id, name, age, gender);
        this.ticketType = normalizeTicketType(ticketType);

        if (entryTime == null || entryTime.trim().isEmpty()) {
            throw new IllegalArgumentException("Entry time cannot be empty.");
        }

        this.entryTime = entryTime.trim();
    }

    /**
     * Creates a visitor with a default entry time.
     */
    public Visitor(String id, String name, int age, String gender, String ticketType) {
        this(id, name, age, gender, ticketType, "Not specified");
    }

    /**
     * Creates a visitor with default ticket type and entry time.
     */
    public Visitor(String id, String name, int age, String gender) {
        this(id, name, age, gender, "Adult", "Not specified");
    }

    public String getTicketType() {
        return ticketType;
    }

    public String getEntryTime() {
        return entryTime;
    }

    private String normalizeTicketType(String ticketType) {
        if (ticketType == null) {
            throw new IllegalArgumentException(
                    "Ticket type must be Adult, Student, Senior, or Child.");
        }

        String value = ticketType.trim();

        if (value.equalsIgnoreCase("Adult")) {
            return "Adult";
        }
        if (value.equalsIgnoreCase("Student")) {
            return "Student";
        }
        if (value.equalsIgnoreCase("Senior")) {
            return "Senior";
        }
        if (value.equalsIgnoreCase("Child")) {
            return "Child";
        }

        throw new IllegalArgumentException(
                "Ticket type must be Adult, Student, Senior, or Child.");
    }

    @Override
    public int compareTo(Visitor other) {
        if (this.getAge() < other.getAge()) {
            return -1;
        }
        if (this.getAge() > other.getAge()) {
            return 1;
        }
        return this.getId().compareTo(other.getId());
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Visitor)) {
            return false;
        }

        Visitor visitor = (Visitor) other;
        return this.getId().equals(visitor.getId());
    }

    @Override
    public int hashCode() {
        return this.getId().hashCode();
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Ticket: " + ticketType
                + ", Entry time: " + entryTime;
    }
}
