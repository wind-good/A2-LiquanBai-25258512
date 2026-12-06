import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Represents the whole theme park.
 */
public class Park {

    private Map<String, Attraction> attractions;
    private Map<String, Staff> staffMembers;
    private Map<String, Visitor> visitors;
    private Map<String, Toilet> toilets;
    private int totalServed;
    private boolean logEnabled = true;

    public Park() {
        this.attractions = new HashMap<>();
        this.staffMembers = new HashMap<>();
        this.visitors = new HashMap<>();
        this.toilets = new HashMap<>();
        this.totalServed = 0;
    }

    public void setLogEnabled(boolean enabled) {
        this.logEnabled = enabled;
    }

    // ------------------------------------------------------------
    // Staff
    // ------------------------------------------------------------

    public void addStaff(Staff staff) {
        if (staff == null) {
            return;
        }

        String id = staff.getId();

        if (staffMembers.containsKey(id) || visitors.containsKey(id)) {
            return;
        }

        staffMembers.put(id, staff);

        if (logEnabled) {
            System.out.println("[PARK] Staff " + id + " added to the park.");
        }
    }

    public Staff findStaff(String id) {
        return staffMembers.get(id);
    }

    public List<Staff> getAllStaff() {
        List<String> ids = new ArrayList<>(staffMembers.keySet());
        Collections.sort(ids);

        List<Staff> result = new ArrayList<>();
        for (String id : ids) {
            result.add(staffMembers.get(id));
        }
        return result;
    }

    public int getStaffCount() {
        return staffMembers.size();
    }

    // ------------------------------------------------------------
    // Visitors
    // ------------------------------------------------------------

    public void addVisitor(Visitor visitor) {
        if (visitor == null) {
            return;
        }

        String id = visitor.getId();

        if (visitors.containsKey(id) || staffMembers.containsKey(id)) {
            return;
        }

        visitors.put(id, visitor);

        if (logEnabled) {
            System.out.println("[PARK] Visitor " + id + " registered in the park.");
        }
    }

    public Visitor findVisitor(String id) {
        return visitors.get(id);
    }

    public List<Visitor> getAllVisitors() {
        List<String> ids = new ArrayList<>(visitors.keySet());
        Collections.sort(ids);

        List<Visitor> result = new ArrayList<>();
        for (String id : ids) {
            result.add(visitors.get(id));
        }
        return result;
    }

    public int getRegisteredVisitorCount() {
        return visitors.size();
    }

    // ------------------------------------------------------------
    // Attractions
    // ------------------------------------------------------------

    public void addAttraction(Attraction attraction) {
        if (attraction == null) {
            return;
        }

        String id = attraction.getId();

        if (attractions.containsKey(id) || toilets.containsKey(id)) {
            return;
        }

        attractions.put(id, attraction);

        if (logEnabled) {
            System.out.println("[PARK] Attraction " + id + " added to the park.");
        }
    }

    public Attraction findAttraction(String id) {
        return attractions.get(id);
    }

    public List<Attraction> getAllAttractions() {
        List<String> ids = new ArrayList<>(attractions.keySet());
        Collections.sort(ids);

        List<Attraction> result = new ArrayList<>();
        for (String id : ids) {
            result.add(attractions.get(id));
        }
        return result;
    }

    public int getAttractionCount() {
        return attractions.size();
    }

    // ------------------------------------------------------------
    // Toilets
    // ------------------------------------------------------------

    public void addToilet(Toilet toilet) {
        if (toilet == null) {
            return;
        }

        String id = toilet.getId();

        if (toilets.containsKey(id) || attractions.containsKey(id)) {
            return;
        }

        toilets.put(id, toilet);

        if (logEnabled) {
            System.out.println("[PARK] Toilet " + id + " added to the park.");
        }
    }

    public Toilet findToilet(String id) {
        return toilets.get(id);
    }

    public List<Toilet> getAllToilets() {
        List<String> ids = new ArrayList<>(toilets.keySet());
        Collections.sort(ids);

        List<Toilet> result = new ArrayList<>();
        for (String id : ids) {
            result.add(toilets.get(id));
        }
        return result;
    }

    public int getToiletCount() {
        return toilets.size();
    }

    // ------------------------------------------------------------
    // Statistics
    // ------------------------------------------------------------

    public int getTotalSeatsServed() {
        int total = 0;

        for (Attraction attraction : attractions.values()) {
            total += attraction.getHistoryCount();
        }

        return total;
    }

    public int getDistinctVisitorsServed() {
        Set<Visitor> distinctVisitors = new HashSet<>();

        for (Attraction attraction : attractions.values()) {
            List<Visitor> history = attraction.getVisitHistory();

            for (Visitor visitor : history) {
                distinctVisitors.add(visitor);
            }
        }

        return distinctVisitors.size();
    }

    public synchronized int getTotalServed() {
        return totalServed;
    }

    public synchronized void addServedCount(int count) {
        if (count > 0) {
            totalServed += count;
        }
    }

    public synchronized void recalculateTotalServed() {
        totalServed = getTotalSeatsServed();
    }

    // ------------------------------------------------------------
    // Running attractions
    // ------------------------------------------------------------

    public void runAllSequentially() {
        System.out.println("[PARK] Running all attractions sequentially.");

        List<Attraction> allAttractions = getAllAttractions();

        for (Attraction attraction : allAttractions) {
            int served = attraction.runCycle();
            addServedCount(served);
        }

        System.out.println("[PARK] Sequential run finished. Total served: "
                + getTotalServed() + ".");
    }

    public void runAllConcurrently() {
        System.out.println("[PARK] Running all attractions concurrently.");

        List<Attraction> allAttractions = getAllAttractions();
        List<Thread> threads = new ArrayList<>();

        for (Attraction attraction : allAttractions) {
            final Attraction currentAttraction = attraction;

            Thread thread = new Thread(new Runnable() {
                @Override
                public void run() {
                    int served = currentAttraction.runCycle();
                    Park.this.addServedCount(served);
                }
            });

            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("[PARK] A thread was interrupted: " + e.getMessage());
            }
        }

        System.out.println("[PARK] Concurrent run finished. Total served: "
                + getTotalServed() + ".");
    }
}
