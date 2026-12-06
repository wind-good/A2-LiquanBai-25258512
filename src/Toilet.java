/**
 * Represents a toilet in the theme park.
 */
public class Toilet implements Inspectable {

    private String id;
    private String name;
    private boolean underInspection;
    private String lastInspectionResult;
    private boolean operational;

    public Toilet(String id, String name) {
        if (!isNumeric(id)) {
            throw new IllegalArgumentException("Toilet ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet name cannot be empty.");
        }

        this.id = id;
        this.name = name;
        this.underInspection = false;
        this.lastInspectionResult = "PASS";
        this.operational = true;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public void beginInspection() {
        this.underInspection = true;
    }

    @Override
    public void recordInspectionResult(String result) {
        if (result == null || result.trim().isEmpty()) {
            return;
        }

        String normalizedResult = result.trim().toUpperCase();
        this.lastInspectionResult = normalizedResult;

        if (normalizedResult.equals("PASS")) {
            this.operational = true;
        } else {
            this.operational = false;
        }
    }

    @Override
    public void endInspection() {
        this.underInspection = false;
    }

    @Override
    public boolean isUnderInspection() {
        return underInspection;
    }

    @Override
    public String getInspectionStatus() {
        if (underInspection) {
            return "Under inspection";
        }
        if (!operational) {
            return "Out of service: " + lastInspectionResult;
        }
        return "Open. Last inspection: " + lastInspectionResult;
    }

    public boolean isOperational() {
        return operational;
    }

    public String getLastInspectionResult() {
        return lastInspectionResult;
    }

    public void restoreInspectionState(boolean underInspection,
            String lastInspectionResult,
            boolean operational) {
        this.underInspection = underInspection;

        if (lastInspectionResult == null || lastInspectionResult.trim().isEmpty()) {
            this.lastInspectionResult = "Not inspected";
        } else {
            this.lastInspectionResult = lastInspectionResult.trim();
        }

        this.operational = operational;
    }

    private boolean isNumeric(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) < '0' || text.charAt(i) > '9') {
                return false;
            }
        }

        return true;
    }

    @Override
    public String toString() {
        return "Toilet ID: " + id
                + ", Name: " + name
                + ", Status: " + getInspectionStatus();
    }
}
