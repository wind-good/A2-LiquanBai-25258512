import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Represents a theme park attraction.
 */
public abstract class Attraction {

    private String id;
    private String name;
    private Staff operator;
    private Queue<Visitor> waitingLine;
    private List<Visitor> visitHistory;
    private int maxBatchSize;
    private int cycleCount;
    private boolean logEnabled = true;

    public Attraction(String id, String name, int maxBatchSize) {
        if (!isNumeric(id)) {
            throw new IllegalArgumentException("Attraction ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction name cannot be empty.");
        }
        if (maxBatchSize <= 0) {
            throw new IllegalArgumentException("Max batch size must be greater than zero.");
        }

        this.id = id;
        this.name = name;
        this.maxBatchSize = maxBatchSize;
        this.operator = null;
        this.waitingLine = new LinkedList<>();
        this.visitHistory = new ArrayList<>();
        this.cycleCount = 0;
    }

    public void setLogEnabled(boolean enabled) {
        this.logEnabled = enabled;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Staff getOperator() {
        return operator;
    }

    public int getMaxBatchSize() {
        return maxBatchSize;
    }

    public int getCycleCount() {
        return cycleCount;
    }

    public int getWaitingCount() {
        return waitingLine.size();
    }

    public int getHistoryCount() {
        return visitHistory.size();
    }

    public List<Visitor> getWaitingVisitors() {
        return new ArrayList<>(waitingLine);
    }

    public List<Visitor> getVisitHistory() {
        return new ArrayList<>(visitHistory);
    }

    public void assignOperator(Staff staff) {
        if (staff == null) {
            if (logEnabled) {
                System.out.println("[OPERATOR] Cannot assign a null staff member.");
            }
            return;
        }

        this.operator = staff;

        if (logEnabled) {
            System.out.println("[OPERATOR] Staff " + staff.getId()
                    + " assigned to " + getType() + " " + id + ".");
        }
    }

    public void removeOperator() {
        if (operator == null) {
            if (logEnabled) {
                System.out.println("[OPERATOR] " + getType() + " " + id + " has no operator.");
            }
            return;
        }

        if (logEnabled) {
            System.out.println("[OPERATOR] Staff " + operator.getId()
                    + " removed from " + getType() + " " + id + ".");
        }

        this.operator = null;
    }

    public void addVisitor(Visitor visitor) {
        if (visitor == null) {
            if (logEnabled) {
                System.out.println("[QUEUE] Cannot add a null visitor.");
            }
            return;
        }

        if (waitingLine.contains(visitor)) {
            if (logEnabled) {
                System.out.println("[QUEUE] Visitor " + visitor.getId()
                        + " is already waiting for " + getType() + " " + id + ".");
            }
            return;
        }

        waitingLine.add(visitor);

        if (logEnabled) {
            System.out.println("[QUEUE] Visitor " + visitor.getId()
                    + " joined the queue of " + getType() + " " + id + ".");
        }
    }

    public Visitor removeNextVisitor() {
        if (waitingLine.isEmpty()) {
            if (logEnabled) {
                System.out.println("[QUEUE] " + getType() + " " + id
                        + " has no waiting visitors.");
            }
            return null;
        }

        Visitor visitor = waitingLine.poll();

        if (logEnabled) {
            System.out.println("[QUEUE] Visitor " + visitor.getId()
                    + " left the queue of " + getType() + " " + id + ".");
        }

        return visitor;
    }

    public void recordVisit(Visitor visitor) {
        if (visitor == null) {
            if (logEnabled) {
                System.out.println("[HISTORY] Cannot record a null visitor.");
            }
            return;
        }

        visitHistory.add(visitor);

        if (logEnabled) {
            System.out.println("[HISTORY] Visitor " + visitor.getId()
                    + " recorded in the history of " + getType() + " " + id + ".");
        }
    }

    /**
     * Clears all waiting visitors.
     * This is used when an inspection fails.
     */
    public void clearWaitingLine() {
        waitingLine.clear();
    }

    public boolean containsVisitor(Visitor visitor) {
        return visitHistory.contains(visitor);
    }

    public void displayQueue() {
        System.out.println("[QUEUE] Waiting line for " + getType() + " " + id + ":");

        if (waitingLine.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }

        for (Visitor visitor : waitingLine) {
            System.out.println("  " + visitor.getId() + " - " + visitor.getName());
        }
    }

    public void displayHistory() {
        System.out.println("[HISTORY] Visit history for " + getType() + " " + id + ":");

        if (visitHistory.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }

        for (Visitor visitor : visitHistory) {
            System.out.println("  " + visitor.toString());
        }
    }

    public int runCycle() {
        if (!canRun()) {
            if (logEnabled) {
                System.out.println("[RUN] " + getType() + " " + id
                        + " cannot run: " + getRefusalReason());
            }
            return 0;
        }

        int served = 0;

        while (served < maxBatchSize && !waitingLine.isEmpty()) {
            Visitor visitor = removeNextVisitor();

            if (visitor != null) {
                recordVisit(visitor);
                served++;
            }
        }

        cycleCount++;

        if (logEnabled) {
            System.out.println("[RUN] " + getType() + " " + id
                    + " completed cycle " + cycleCount
                    + " with " + served + " visitor(s).");
        }

        return served;
    }

    public abstract boolean canRun();

    public abstract String getRefusalReason();

    public abstract String getType();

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
        String operatorId = "none";

        if (operator != null) {
            operatorId = operator.getId();
        }

        return getType() + " ID: " + id
                + ", Name: " + name
                + ", Operator: " + operatorId
                + ", Waiting: " + waitingLine.size()
                + ", Served: " + visitHistory.size()
                + ", Cycles: " + cycleCount;
    }
}
