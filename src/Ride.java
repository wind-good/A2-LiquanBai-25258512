/**
 * Represents a ride in the theme park.
 */
public class Ride extends Attraction implements Inspectable {

    private boolean underInspection;
    private String lastInspectionResult;
    private boolean operational;

    public Ride(String id, String name, int maxBatchSize) {
        super(id, name, maxBatchSize);
        this.underInspection = false;
        this.lastInspectionResult = "PASS";
        this.operational = true;
    }

    @Override
    public boolean canRun() {
        if (getOperator() == null) {
            return false;
        }
        if (underInspection) {
            return false;
        }
        if (!operational) {
            return false;
        }
        if (getWaitingCount() == 0) {
            return false;
        }
        return true;
    }

    @Override
    public String getRefusalReason() {
        if (getOperator() == null) {
            return "no operator";
        }
        if (underInspection) {
            return "closed for inspection";
        }
        if (!operational) {
            return "out of service";
        }
        if (getWaitingCount() == 0) {
            return "no visitors waiting";
        }
        return "unknown reason";
    }

    @Override
    public String getType() {
        return "Ride";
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
            clearWaitingLine();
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

    @Override
    public String toString() {
        return super.toString() + ", Inspection: " + getInspectionStatus();
    }
}
