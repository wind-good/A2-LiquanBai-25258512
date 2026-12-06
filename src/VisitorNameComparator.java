import java.util.Comparator;

/**
 * Compares visitors by name, then ticket type, then ID.
 * This is the second ordering required by Part 4.
 */
public class VisitorNameComparator implements Comparator<Visitor> {

    @Override
    public int compare(Visitor first, Visitor second) {
        int nameResult = first.getName().compareTo(second.getName());
        if (nameResult != 0) {
            return nameResult;
        }

        int ticketResult = first.getTicketType().compareTo(second.getTicketType());
        if (ticketResult != 0) {
            return ticketResult;
        }

        return first.getId().compareTo(second.getId());
    }
}
