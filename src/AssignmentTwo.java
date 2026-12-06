import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Main entry point.
 * It provides a three-option menu and the eight-part demonstration.
 */
public class AssignmentTwo {

    public static void main(String[] args) {
        ConsoleInput input = new ConsoleInput();
        ParkApp parkApp = null;
        boolean running = true;

        while (running) {
            printStartupMenu();
            int choice = input.readInt("Choose an option: ", 1, 3);

            switch (choice) {
                case 1:
                    if (parkApp == null) {
                        parkApp = new ParkApp(input);
                    }
                    parkApp.start();
                    break;
                case 2:
                    runAllDemos();
                    input.readInt("Enter 0 to return to the previous menu: ", 0, 0);
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }

        input.close();
        System.out.println("Goodbye.");
    }

    private static void printStartupMenu() {
        System.out.println("\n========== Main Menu ==========");
        System.out.println("1. Enter Park Administration");
        System.out.println("2. Run Brief Demonstration (Part 1-8)");
        System.out.println("3. Exit");
    }

    public static void runAllDemos() {
        System.out.println("==================================================");
        System.out.println(" PROG2004 Assessment 2 - AssignmentTwo");
        System.out.println(" Theme Park Attraction and Visitor Management");
        System.out.println("==================================================");

        demoPart1();
        demoPart2();
        demoPart3();
        demoPart4();
        demoPart5();
        demoPart6();
        demoPart7();
        demoPart8();

        System.out.println("==================================================");
        System.out.println(" End of demonstration.");
        System.out.println("==================================================");
    }

    private static void demoPart1() {
        System.out.println("\n===== PART 1: Modelling the park's people =====");

        Park park = SampleData.createPark();

        Staff staff1 = park.findStaff("1001");
        Staff staff2 = park.findStaff("1002");

        Visitor visitor1 = park.findVisitor("2001");
        Visitor visitor2 = park.findVisitor("2002");
        Visitor visitor3 = park.findVisitor("2003");

        System.out.println("Staff members:");
        System.out.println("  " + staff1);
        System.out.println("  " + staff2);

        System.out.println("Visitors before sorting:");
        System.out.println("  " + visitor1);
        System.out.println("  " + visitor2);
        System.out.println("  " + visitor3);

        List<Visitor> visitors = new ArrayList<>();
        visitors.add(visitor1);
        visitors.add(visitor2);
        visitors.add(visitor3);

        Collections.sort(visitors);

        System.out.println("Visitors after sorting by age:");
        for (Visitor visitor : visitors) {
            System.out.println("  " + visitor);
        }

        Visitor samePerson = new Visitor("2001", "Bobby", 22, "M", "Adult", "09:00-12:00");
        System.out.println("Visitor 2001 equals another object with ID 2001: "
                + visitor1.equals(samePerson));
    }

    private static void demoPart2() {
        System.out.println("\n===== PART 2: Modelling the park's attractions =====");

        Park park = SampleData.createPark();

        Staff staff1 = park.findStaff("1001");
        Staff staff2 = park.findStaff("1002");

        Ride ride = (Ride) park.findAttraction("3001");
        Show show = (Show) park.findAttraction("3002");
        Toilet toilet = park.findToilet("4001");

        System.out.println("Created attractions:");
        System.out.println("  " + ride);
        System.out.println("  " + show);
        System.out.println("  " + toilet);

        ride.removeOperator();
        show.removeOperator();

        ride.assignOperator(staff1);
        show.assignOperator(staff2);

        System.out.println("After assigning operators:");
        System.out.println("  " + ride);
        System.out.println("  " + show);

        show.removeOperator();
        System.out.println("After removing the show operator:");
        System.out.println("  " + show);

        System.out.println("Inspecting the ride (it is closed while the inspection runs):");
        ride.beginInspection();
        System.out.println("  Ride status during inspection: " + ride.getInspectionStatus());
        System.out.println("  Attempting to run the ride while it is closed:");
        ride.runCycle();
        ride.recordInspectionResult("PASS");
        ride.endInspection();
        System.out.println("  Ride status after inspection: " + ride.getInspectionStatus());

        System.out.println("Inspecting the toilet (it is closed while the inspection runs):");
        toilet.beginInspection();
        System.out.println("  Toilet status during inspection: " + toilet.getInspectionStatus());
        toilet.recordInspectionResult("PASS");
        toilet.endInspection();
        System.out.println("  Toilet status after inspection: " + toilet.getInspectionStatus());

        System.out.println("The same inspections through Staff.performInspection() "
                + "(one shared contract for both types):");
        staff1.performInspection(ride, "PASS");
        staff1.performInspection(toilet, "PASS");
    }

    private static void demoPart3() {
        System.out.println("\n===== PART 3: Managing the waiting line =====");

        Park park = SampleData.createPark();

        Ride ride = (Ride) park.findAttraction("3001");
        Visitor visitor3 = park.findVisitor("2003");

        System.out.println("Initial waiting line:");
        ride.displayQueue();

        System.out.println("Adding visitor 2003:");
        ride.addVisitor(visitor3);
        ride.displayQueue();

        System.out.println("Serving the next visitor:");
        Visitor next = ride.removeNextVisitor();

        if (next != null) {
            System.out.println("  Next visitor: " + next.getId()
                    + " - " + next.getName());
        }

        System.out.println("Waiting line after serving one visitor:");
        ride.displayQueue();
    }

    private static void demoPart4() {
        System.out.println("\n===== PART 4: Building the visit history =====");

        Park park = SampleData.createPark();

        Show show = (Show) park.findAttraction("3004");

        Visitor visitor1 = park.findVisitor("2004");
        Visitor visitor2 = park.findVisitor("2005");
        Visitor visitor3 = park.findVisitor("2006");

        show.recordVisit(visitor1);
        show.recordVisit(visitor2);
        show.recordVisit(visitor3);
        show.recordVisit(visitor1);

        System.out.println("History in service order:");
        show.displayHistory();

        System.out.println("History count: " + show.getHistoryCount());
        System.out.println("Contains visitor 2004: "
                + show.containsVisitor(visitor1));

        List<Visitor> historyByAge = show.getVisitHistory();
        Collections.sort(historyByAge);

        System.out.println("History sorted by age:");
        for (Visitor visitor : historyByAge) {
            System.out.println("  " + visitor);
        }

        List<Visitor> historyByName = show.getVisitHistory();
        Collections.sort(historyByName, new VisitorNameComparator());

        System.out.println("History sorted by name, then ticket type, then ID:");
        for (Visitor visitor : historyByName) {
            System.out.println("  " + visitor);
        }
    }

    private static void demoPart5() {
        System.out.println("\n===== PART 5: Operating an attraction =====");

        Park park = SampleData.createPark();

        Ride ride1 = (Ride) park.findAttraction("3001");
        Ride ride6 = (Ride) park.findAttraction("3006");
        Show show = (Show) park.findAttraction("3002");

        Staff staff1 = park.findStaff("1001");
        Staff staff2 = park.findStaff("1002");
        Visitor visitor7 = park.findVisitor("2007");

        System.out.println("Ride 3006 without an operator:");
        ride6.removeOperator();
        ride6.runCycle();

        System.out.println("Ride 3006 with an operator but no waiting visitors:");
        ride6.removeNextVisitor();
        ride6.assignOperator(staff1);
        ride6.runCycle();

        System.out.println("Ride 3001 with an operator and waiting visitors:");
        ride1.addVisitor(visitor7);
        ride1.displayQueue();
        ride1.runCycle();
        ride1.runCycle();

        System.out.println("Ride 3001 history:");
        ride1.displayHistory();
        System.out.println("Cycle count: " + ride1.getCycleCount());

        System.out.println("Checking the ride:");
        ride1.beginInspection();
        System.out.println("  Status during inspection: "
                + ride1.getInspectionStatus());
        System.out.println("  Trying to run while closed:");
        ride1.runCycle();
        ride1.recordInspectionResult("PASS");
        ride1.endInspection();
        System.out.println("  Status after inspection: "
                + ride1.getInspectionStatus());

        System.out.println("Show 3002 with an operator:");
        show.assignOperator(staff2);
        show.runCycle();
        System.out.println("Show 3002 again, with an empty queue:");
        show.runCycle();
        System.out.println("Show cycle count: " + show.getCycleCount());
    }

    private static void demoPart6() {
        System.out.println("\n===== PART 6: Managing the park =====");

        Park park = SampleData.createPark();

        park.runAllSequentially();

        System.out.println("Finding attraction 3002:");
        Attraction found = park.findAttraction("3002");

        if (found != null) {
            System.out.println("  " + found);
        }

        System.out.println("Attraction summary:");
        for (Attraction attraction : park.getAllAttractions()) {
            System.out.println("  " + attraction.getId()
                    + " served " + attraction.getHistoryCount()
                    + " visitor(s).");
        }

        System.out.println("Total seats served: " + park.getTotalSeatsServed());
        System.out.println("Distinct visitors served: "
                + park.getDistinctVisitorsServed());
        System.out.println("Registered visitors: "
                + park.getRegisteredVisitorCount());
    }

    private static void demoPart7() {
        System.out.println("\n===== PART 7: Backing up and restoring the park =====");

        Park park = SampleData.createPark();

        park.runAllSequentially();

        Ride ride = (Ride) park.findAttraction("3001");
        ride.recordInspectionResult("FAIL");
        ride.addVisitor(park.findVisitor("2003"));

        String path = "park_data.txt";
        ParkFileManager manager = new ParkFileManager();

        System.out.println("Park details before saving:");
        List<String> before = describePark(park);
        for (String line : before) {
            System.out.println("  " + line);
        }

        try {
            manager.save(park, path);
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save park data: " + e.getMessage());
        }

        try {
            Park loadedPark = manager.load(path);

            System.out.println("Park details after loading:");
            List<String> after = describePark(loadedPark);
            for (String line : after) {
                System.out.println("  " + line);
            }

            System.out.println("[CHECK] Attraction count matches: "
                    + (park.getAttractionCount() == loadedPark.getAttractionCount()));
            System.out.println("[CHECK] Operators, waiting lines and histories match: "
                    + before.equals(after));
            System.out.println("[CHECK] Total seats served matches: "
                    + (park.getTotalSeatsServed() == loadedPark.getTotalSeatsServed()));

            Ride loadedRide = (Ride) loadedPark.findAttraction("3001");

            if (loadedRide != null) {
                System.out.println("  Ride 3001 status: "
                        + loadedRide.getInspectionStatus());
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not load park data: " + e.getMessage());
        }

        try {
            manager.load("missing-park-data.txt");
        } catch (IOException e) {
            System.out.println("[TEST] Missing file handled: " + e.getMessage());
        }

        try (FileWriter writer = new FileWriter("corrupt-park-data.txt")) {
            writer.write("STAFF|bad-line\n");
            writer.write("WAITING|9999|8888\n");
        } catch (IOException e) {
            System.out.println("[ERROR] Could not create corrupt file: " + e.getMessage());
        }

        try {
            Park brokenPark = manager.load("corrupt-park-data.txt");
            System.out.println("[TEST] Corrupt file loaded safely. Attractions: "
                    + brokenPark.getAttractionCount());
        } catch (IOException e) {
            System.out.println("[TEST] Corrupt file handled: " + e.getMessage());
        }
    }

    /**
     * Builds one readable line per attraction showing its operator,
     * waiting visitors and served visitors, so two parks can be compared.
     */
    private static List<String> describePark(Park park) {
        List<String> details = new ArrayList<>();

        for (Attraction attraction : park.getAllAttractions()) {
            String operatorId = "none";

            if (attraction.getOperator() != null) {
                operatorId = attraction.getOperator().getId();
            }

            StringBuilder waiting = new StringBuilder();
            for (Visitor visitor : attraction.getWaitingVisitors()) {
                if (waiting.length() > 0) {
                    waiting.append(",");
                }
                waiting.append(visitor.getId());
            }

            StringBuilder history = new StringBuilder();
            for (Visitor visitor : attraction.getVisitHistory()) {
                if (history.length() > 0) {
                    history.append(",");
                }
                history.append(visitor.getId());
            }

            details.add(attraction.getId()
                    + " (" + attraction.getType() + ")"
                    + " operator=" + operatorId
                    + " waiting=[" + waiting + "]"
                    + " history=[" + history + "]");
        }

        return details;
    }

    private static void demoPart8() {
        System.out.println("\n===== PART 8: Running the park concurrently =====");

        Park park = SampleData.createPark();
        park.runAllConcurrently();

        System.out.println("Final total served: " + park.getTotalServed());
        System.out.println("Total seats in histories: "
                + park.getTotalSeatsServed());
        System.out.println("Distinct visitors served: "
                + park.getDistinctVisitorsServed());
    }
}
