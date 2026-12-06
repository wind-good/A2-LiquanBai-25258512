/**
 * Represents a staff member who works in the theme park.
 */
public class Staff extends Person {

    private String position;
    private String phone;
    private String email;

    public Staff(String id, String name, int age, String gender,
            String position, String phone, String email) {
        super(id, name, age, gender);

        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be empty.");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone cannot be empty.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }

        this.position = position.trim();
        this.phone = phone.trim();
        this.email = email.trim();
    }

    public Staff(String id, String name, int age, String gender, String position) {
        this(id, name, age, gender, position, "Not provided", "Not provided");
    }

    public String getPosition() {
        return position;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    /**
     * Performs an inspection and prints one short result message.
     */
    public void performInspection(Inspectable target, String result) {
        if (target == null) {
            System.out.println("[INSPECTION] Cannot inspect: target is null.");
            return;
        }

        if (result == null || result.trim().isEmpty()) {
            System.out.println("[INSPECTION] Cannot record an empty inspection result.");
            return;
        }

        String normalizedResult = result.trim().toUpperCase();

        target.beginInspection();
        target.recordInspectionResult(normalizedResult);
        target.endInspection();

        System.out.println("[INSPECTION] Inspection result recorded: "
                + normalizedResult + ".");
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Position: " + position
                + ", Phone: " + phone
                + ", Email: " + email;
    }
}
