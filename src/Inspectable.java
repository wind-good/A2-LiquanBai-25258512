/**
 * Represents an object that can be inspected by a staff member.
 * Both attractions and facilities such as toilets can implement this interface.
 */
public interface Inspectable {

    /**
     * Starts an inspection and marks the object as closed.
     */
    void beginInspection();

    /**
     * Records the result of the inspection.
     * For example, the result may be "PASS" or "FAIL".
     */
    void recordInspectionResult(String result);

    /**
     * Ends the inspection and reopens the object if appropriate.
     */
    void endInspection();

    /**
     * Returns true if the object is currently under inspection.
     */
    boolean isUnderInspection();

    /**
     * Returns a readable description of the current inspection status.
     */
    String getInspectionStatus();
}
