/**
 * Represents a show in the theme park.
 * A show can run whenever it has an operator,
 * even if no visitors are waiting.
 */
public class Show extends Attraction {

    /**
     * Creates a show with a unique ID, a name and a batch size.
     */
    public Show(String id, String name, int maxBatchSize) {
        super(id, name, maxBatchSize);
    }

    /**
     * A show only needs an operator to run.
     * An empty performance still counts as a cycle.
     */
    @Override
    public boolean canRun() {
        return getOperator() != null;
    }

    /**
     * Returns the reason why the show cannot run.
     */
    @Override
    public String getRefusalReason() {
        if (getOperator() == null) {
            return "no operator";
        }
        return "unknown reason";
    }

    @Override
    public String getType() {
        return "Show";
    }
}
