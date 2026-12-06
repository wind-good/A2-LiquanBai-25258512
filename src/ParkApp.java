import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Interactive console application for the theme park system.
 * This class does not contain a main method.
 */
public class ParkApp {

    private Park park;
    private final ConsoleInput input;

    public ParkApp(ConsoleInput input) {
        this.input = input;
        this.park = SampleData.createPark();
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = input.readInt("Choose an option: ", 0, 7);

            switch (choice) {
                case 1:
                    staffMenu();
                    break;
                case 2:
                    visitorMenu();
                    break;
                case 3:
                    attractionMenu();
                    break;
                case 4:
                    queueMenu();
                    break;
                case 5:
                    runMenu();
                    break;
                case 6:
                    reportMenu();
                    break;
                case 7:
                    backupMenu();
                    break;
                case 0:
                    Boolean saveBeforeExit =
                            readYesNoOrCancel("Save park data before returning? (y/n, 0 to cancel): ");

                    if (saveBeforeExit == null) {
                        System.out.println("[INFO] Cancelled.");
                        break;
                    }

                    if (saveBeforeExit.booleanValue()) {
                        boolean saved = savePark();

                        if (!saved) {
                            System.out.println("[INFO] Return cancelled because data was not saved.");
                            break;
                        }
                    }

                    running = false;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }

        System.out.println("[INFO] Returning to main menu.");
    }

    private void printMainMenu() {
        System.out.println("\n========== Theme Park Management System ==========");
        System.out.println("1. Staff Management");
        System.out.println("2. Visitor Management");
        System.out.println("3. Attraction Management");
        System.out.println("4. Queue Operations");
        System.out.println("5. Run Attractions");
        System.out.println("6. Reports");
        System.out.println("7. Backup / Restore");
        System.out.println("0. Back to Main Menu");
    }

    // ------------------------------------------------------------
    // Staff management
    // ------------------------------------------------------------

    private void staffMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Staff Management ---");
            System.out.println("1. Add staff");
            System.out.println("2. List all staff");
            System.out.println("3. Find staff by ID");
            System.out.println("0. Back");

            int choice = input.readInt("Choose an option: ", 0, 3);

            switch (choice) {
                case 1:
                    addStaff();
                    break;
                case 2:
                    listStaff();
                    break;
                case 3:
                    findStaff();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    private void addStaff() {
        String id;

        while (true) {
            id = readTextOrCancel("Staff ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            if (!isNumeric(id)) {
                System.out.println("[ERROR] ID must contain digits only.");
                continue;
            }

            if (park.findStaff(id) != null || park.findVisitor(id) != null) {
                System.out.println("[ERROR] A person with ID " + id + " already exists.");
                continue;
            }

            break;
        }

        String name = readTextOrCancel("Name (0 to cancel): ");

        if (name == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        Integer age = readIntOrCancel("Age (1-120, 0 to cancel): ", 1, 120);

        if (age == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        String gender = readGenderOrCancel("Gender (M/F, 0 to cancel): ");

        if (gender == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        String position = readTextOrCancel("Position (0 to cancel): ");

        if (position == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        String phone = readTextOrCancel("Phone (0 to cancel): ");

        if (phone == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        String email = readTextOrCancel("Email (0 to cancel): ");

        if (email == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        try {
            Staff staff = new Staff(
                    id,
                    name,
                    age.intValue(),
                    gender,
                    position,
                    phone,
                    email
            );
            park.addStaff(staff);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private void listStaff() {
        System.out.println("[INFO] Staff members:");

        for (Staff staff : park.getAllStaff()) {
            System.out.println("  " + staff);
        }
    }

    private void findStaff() {
        while (true) {
            String id = readTextOrCancel("Staff ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            Staff staff = park.findStaff(id);

            if (staff != null) {
                System.out.println("  " + staff);
                return;
            }

            System.out.println("[ERROR] Staff " + id + " not found. Please try again.");
        }
    }

    // ------------------------------------------------------------
    // Visitor management
    // ------------------------------------------------------------

    private void visitorMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Visitor Management ---");
            System.out.println("1. Register visitor");
            System.out.println("2. List all visitors");
            System.out.println("3. Find visitor by ID");
            System.out.println("0. Back");

            int choice = input.readInt("Choose an option: ", 0, 3);

            switch (choice) {
                case 1:
                    addVisitor();
                    break;
                case 2:
                    listVisitors();
                    break;
                case 3:
                    findVisitor();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    private void addVisitor() {
        String id;

        while (true) {
            id = readTextOrCancel("Visitor ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            if (!isNumeric(id)) {
                System.out.println("[ERROR] ID must contain digits only.");
                continue;
            }

            if (park.findVisitor(id) != null || park.findStaff(id) != null) {
                System.out.println("[ERROR] A person with ID " + id + " already exists.");
                continue;
            }

            break;
        }

        String name = readTextOrCancel("Name (0 to cancel): ");

        if (name == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        Integer age = readIntOrCancel("Age (1-120, 0 to cancel): ", 1, 120);

        if (age == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        String gender = readGenderOrCancel("Gender (M/F, 0 to cancel): ");

        if (gender == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        String ticketType = readTicketTypeOrCancel();

        if (ticketType == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        String entryTime = readTextOrCancel(
                "Entry time (e.g. 09:00-12:00, 0 to cancel): ");

        if (entryTime == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        try {
            Visitor visitor = new Visitor(
                    id,
                    name,
                    age.intValue(),
                    gender,
                    ticketType,
                    entryTime
            );
            park.addVisitor(visitor);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private void listVisitors() {
        System.out.println("[INFO] Visitors:");

        for (Visitor visitor : park.getAllVisitors()) {
            System.out.println("  " + visitor);
        }
    }

    private void findVisitor() {
        while (true) {
            String id = readTextOrCancel("Visitor ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            Visitor visitor = park.findVisitor(id);

            if (visitor != null) {
                System.out.println("  " + visitor);
                return;
            }

            System.out.println("[ERROR] Visitor " + id + " not found. Please try again.");
        }
    }

    // ------------------------------------------------------------
    // Attraction management
    // ------------------------------------------------------------

    private void attractionMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Attraction Management ---");
            System.out.println("1. Add Ride");
            System.out.println("2. Add Show");
            System.out.println("3. Add Toilet");
            System.out.println("4. List all attractions and toilets");
            System.out.println("5. Assign operator");
            System.out.println("6. Remove operator");
            System.out.println("7. Inspect a Ride or Toilet");
            System.out.println("0. Back");

            int choice = input.readInt("Choose an option: ", 0, 7);

            switch (choice) {
                case 1:
                    addRide();
                    break;
                case 2:
                    addShow();
                    break;
                case 3:
                    addToilet();
                    break;
                case 4:
                    listAttractions();
                    break;
                case 5:
                    assignOperator();
                    break;
                case 6:
                    removeOperator();
                    break;
                case 7:
                    inspectObject();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    private void addRide() {
        String id;

        while (true) {
            id = readTextOrCancel("Ride ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            if (!isNumeric(id)) {
                System.out.println("[ERROR] ID must contain digits only.");
                continue;
            }

            if (park.findAttraction(id) != null || park.findToilet(id) != null) {
                System.out.println("[ERROR] An object with ID " + id + " already exists.");
                continue;
            }

            break;
        }

        String name = readTextOrCancel("Ride name (0 to cancel): ");

        if (name == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        Integer maxBatch = readIntOrCancel(
                "Max visitors per cycle (1-100, 0 to cancel): ", 1, 100);

        if (maxBatch == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        try {
            Ride ride = new Ride(id, name, maxBatch.intValue());
            park.addAttraction(ride);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private void addShow() {
        String id;

        while (true) {
            id = readTextOrCancel("Show ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            if (!isNumeric(id)) {
                System.out.println("[ERROR] ID must contain digits only.");
                continue;
            }

            if (park.findAttraction(id) != null || park.findToilet(id) != null) {
                System.out.println("[ERROR] An object with ID " + id + " already exists.");
                continue;
            }

            break;
        }

        String name = readTextOrCancel("Show name (0 to cancel): ");

        if (name == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        Integer maxBatch = readIntOrCancel(
                "Max visitors per performance (1-100, 0 to cancel): ", 1, 100);

        if (maxBatch == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        try {
            Show show = new Show(id, name, maxBatch.intValue());
            park.addAttraction(show);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private void addToilet() {
        String id;

        while (true) {
            id = readTextOrCancel("Toilet ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            if (!isNumeric(id)) {
                System.out.println("[ERROR] ID must contain digits only.");
                continue;
            }

            if (park.findToilet(id) != null || park.findAttraction(id) != null) {
                System.out.println("[ERROR] An object with ID " + id + " already exists.");
                continue;
            }

            break;
        }

        String name = readTextOrCancel("Toilet name (0 to cancel): ");

        if (name == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        try {
            Toilet toilet = new Toilet(id, name);
            park.addToilet(toilet);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private void listAttractions() {
        System.out.println("[INFO] Attractions:");

        for (Attraction attraction : park.getAllAttractions()) {
            System.out.println("  " + attraction);
        }

        System.out.println("[INFO] Toilets:");

        for (Toilet toilet : park.getAllToilets()) {
            System.out.println("  " + toilet);
        }
    }

    private void assignOperator() {
        Attraction attraction = selectAttraction();

        if (attraction == null) {
            return;
        }

        Staff staff = selectStaff();

        if (staff == null) {
            return;
        }

        attraction.assignOperator(staff);
    }

    private void removeOperator() {
        Attraction attraction = selectAttraction();

        if (attraction == null) {
            return;
        }

        attraction.removeOperator();
    }

    private void inspectObject() {
        Inspectable target = selectInspectable();

        if (target == null) {
            return;
        }

        Staff staff = selectStaff();

        if (staff == null) {
            return;
        }

        String result = "";

        while (true) {
            String answer = readTextOrCancel("Result (PASS/FAIL, 0 to cancel): ");

            if (answer == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            if (answer.equalsIgnoreCase("PASS")
                    || answer.equalsIgnoreCase("FAIL")) {
                result = answer.toUpperCase();
                break;
            }

            System.out.println("[ERROR] Result must be PASS or FAIL.");
        }

        staff.performInspection(target, result);
    }

    // ------------------------------------------------------------
    // Queue operations
    // ------------------------------------------------------------

    private void queueMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Queue Operations ---");
            System.out.println("1. Visitor joins an attraction queue");
            System.out.println("2. View waiting line");
            System.out.println("3. View visit history");
            System.out.println("0. Back");

            int choice = input.readInt("Choose an option: ", 0, 3);

            switch (choice) {
                case 1:
                    joinQueue();
                    break;
                case 2:
                    viewQueue();
                    break;
                case 3:
                    viewHistory();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    private void joinQueue() {
        Attraction attraction = selectAttraction();

        if (attraction == null) {
            return;
        }

        Visitor visitor = selectVisitor();

        if (visitor == null) {
            return;
        }

        attraction.addVisitor(visitor);
    }

    private void viewQueue() {
        Attraction attraction = selectAttraction();

        if (attraction == null) {
            return;
        }

        attraction.displayQueue();
    }

    private void viewHistory() {
        Attraction attraction = selectAttraction();

        if (attraction == null) {
            return;
        }

        attraction.displayHistory();
    }

    // ------------------------------------------------------------
    // Run attractions
    // ------------------------------------------------------------

    private void runMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Run Attractions ---");
            System.out.println("1. Run one attraction for one cycle");
            System.out.println("2. Run all attractions sequentially");
            System.out.println("3. Run all attractions concurrently");
            System.out.println("0. Back");

            int choice = input.readInt("Choose an option: ", 0, 3);

            switch (choice) {
                case 1:
                    runOneAttraction();
                    break;
                case 2:
                    park.runAllSequentially();
                    break;
                case 3:
                    park.runAllConcurrently();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    private void runOneAttraction() {
        Attraction attraction = selectAttraction();

        if (attraction == null) {
            return;
        }

        int served = attraction.runCycle();
        park.addServedCount(served);
        System.out.println("[INFO] Served " + served + " visitor(s).");
    }

    // ------------------------------------------------------------
    // Reports
    // ------------------------------------------------------------

    private void reportMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Reports ---");
            System.out.println("1. Park summary");
            System.out.println("2. Attraction detail");
            System.out.println("3. Visitor journey");
            System.out.println("4. Staff report");
            System.out.println("0. Back");

            int choice = input.readInt("Choose an option: ", 0, 4);

            switch (choice) {
                case 1:
                    parkSummary();
                    break;
                case 2:
                    attractionDetail();
                    break;
                case 3:
                    visitorJourney();
                    break;
                case 4:
                    staffReport();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    private void parkSummary() {
        StringBuilder report = new StringBuilder();

        report.append("\n[REPORT] Park Summary\n");
        report.append("  Attractions: ").append(park.getAttractionCount()).append("\n");
        report.append("  Toilets: ").append(park.getToiletCount()).append("\n");
        report.append("  Staff: ").append(park.getStaffCount()).append("\n");
        report.append("  Registered visitors: ").append(park.getRegisteredVisitorCount()).append("\n");
        report.append("  Total seats served: ").append(park.getTotalSeatsServed()).append("\n");
        report.append("  Distinct visitors served: ").append(park.getDistinctVisitorsServed()).append("\n");
        report.append("  Running total: ").append(park.getTotalServed()).append("\n");

        System.out.print(report.toString());
        saveReportIfRequested(report.toString(), "park_summary.txt");
    }

    private void attractionDetail() {
        Attraction attraction = selectAttraction();

        if (attraction == null) {
            return;
        }

        StringBuilder report = new StringBuilder();

        report.append("\n[REPORT] Attraction Detail\n");
        report.append("  ").append(attraction).append("\n");
        report.append("  Max batch size: ").append(attraction.getMaxBatchSize()).append("\n");
        report.append("  Waiting count: ").append(attraction.getWaitingCount()).append("\n");
        report.append("  History count: ").append(attraction.getHistoryCount()).append("\n");
        report.append("  Cycle count: ").append(attraction.getCycleCount()).append("\n");

        report.append("  Waiting line:\n");
        List<Visitor> waitingVisitors = attraction.getWaitingVisitors();
        if (waitingVisitors.isEmpty()) {
            report.append("    (empty)\n");
        } else {
            for (Visitor visitor : waitingVisitors) {
                report.append("    ").append(visitor.getId())
                        .append(" - ").append(visitor.getName()).append("\n");
            }
        }

        report.append("  History:\n");
        List<Visitor> history = attraction.getVisitHistory();
        if (history.isEmpty()) {
            report.append("    (empty)\n");
        } else {
            for (Visitor visitor : history) {
                report.append("    ").append(visitor.toString()).append("\n");
            }
        }

        System.out.print(report.toString());
        saveReportIfRequested(report.toString(),
                "attraction_" + attraction.getId() + "_report.txt");
    }

    private void visitorJourney() {
        Visitor visitor = selectVisitor();

        if (visitor == null) {
            return;
        }

        StringBuilder report = new StringBuilder();

        report.append("\n[REPORT] Visitor Journey for ")
                .append(visitor.getId())
                .append(" - ")
                .append(visitor.getName())
                .append("\n");

        boolean found = false;

        for (Attraction attraction : park.getAllAttractions()) {
            if (attraction.containsVisitor(visitor)) {
                report.append("  Visited: ")
                        .append(attraction.getId())
                        .append(" - ")
                        .append(attraction.getName())
                        .append("\n");
                found = true;
            }

            if (attraction.getWaitingVisitors().contains(visitor)) {
                report.append("  Waiting: ")
                        .append(attraction.getId())
                        .append(" - ")
                        .append(attraction.getName())
                        .append("\n");
                found = true;
            }
        }

        if (!found) {
            report.append("  No activity found.\n");
        }

        System.out.print(report.toString());
        saveReportIfRequested(report.toString(),
                "visitor_" + visitor.getId() + "_journey.txt");
    }

    private void staffReport() {
        List<Staff> staffList = park.getAllStaff();

        StringBuilder report = new StringBuilder();
        report.append("\n[REPORT] Staff Report\n");
        report.append("Total staff: ").append(staffList.size()).append("\n\n");
        report.append("ID | Name | Age | Gender | Position | Phone | Email | Assigned Attraction\n");

        Map<String, Integer> positionCounts = new HashMap<>();

        for (Staff staff : staffList) {
            String assignedAttraction = "";

            for (Attraction attraction : park.getAllAttractions()) {
                Staff operator = attraction.getOperator();

                if (operator != null && operator.getId().equals(staff.getId())) {
                    if (!assignedAttraction.isEmpty()) {
                        assignedAttraction += ", ";
                    }
                    assignedAttraction += attraction.getId()
                            + " " + attraction.getName();
                }
            }

            if (assignedAttraction.isEmpty()) {
                assignedAttraction = "None";
            }

            report.append(staff.getId()).append(" | ")
                    .append(staff.getName()).append(" | ")
                    .append(staff.getAge()).append(" | ")
                    .append(staff.getGender()).append(" | ")
                    .append(staff.getPosition()).append(" | ")
                    .append(staff.getPhone()).append(" | ")
                    .append(staff.getEmail()).append(" | ")
                    .append(assignedAttraction).append("\n");

            Integer count = positionCounts.get(staff.getPosition());

            if (count == null) {
                positionCounts.put(staff.getPosition(), Integer.valueOf(1));
            } else {
                positionCounts.put(staff.getPosition(),
                        Integer.valueOf(count.intValue() + 1));
            }
        }

        report.append("\nStaff by position:\n");

        List<String> positions = new ArrayList<>(positionCounts.keySet());
        Collections.sort(positions);

        for (String position : positions) {
            report.append("  ").append(position).append(": ")
                    .append(positionCounts.get(position)).append("\n");
        }

        System.out.print(report.toString());
        saveReportIfRequested(report.toString(), "staff_report.txt");
    }

    private void saveReportIfRequested(String content, String defaultFileName) {
        Boolean save = readYesNoOrCancel("Save this report to file? (y/n, 0 to cancel): ");

        if (save == null) {
            System.out.println("[INFO] Cancelled.");
            return;
        }

        if (!save.booleanValue()) {
            System.out.println("[INFO] Report not saved.");
            return;
        }

        while (true) {
            String path = readTextOrCancel(
                    "File path (e.g. " + defaultFileName + ", 0 to cancel): ");

            if (path == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
                writer.write(content);
                System.out.println("[SAVE] Report saved to: "
                        + new java.io.File(path).getAbsolutePath());
                return;
            } catch (IOException e) {
                System.out.println("[ERROR] Could not save report: " + e.getMessage());
                System.out.println("[INFO] Please try another path.");
            }
        }
    }

    // ------------------------------------------------------------
    // Backup and restore
    // ------------------------------------------------------------

    private void backupMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Backup / Restore ---");
            System.out.println("1. Save park data");
            System.out.println("2. Load park data");
            System.out.println("3. Show data file path");
            System.out.println("0. Back");

            int choice = input.readInt("Choose an option: ", 0, 3);

            switch (choice) {
                case 1:
                    savePark();
                    break;
                case 2:
                    loadPark();
                    break;
                case 3:
                    System.out.println("[INFO] Default data file: park_data.txt");
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option.");
            }
        }
    }

    private boolean savePark() {
        while (true) {
            String path = readTextOrCancel("File path (0 to cancel): ");

            if (path == null) {
                System.out.println("[INFO] Cancelled.");
                return false;
            }

            ParkFileManager manager = new ParkFileManager();

            try {
                manager.save(park, path);
                return true;
            } catch (IOException e) {
                System.out.println("[ERROR] Could not save park data: " + e.getMessage());
                System.out.println("[INFO] Please try another path.");
            }
        }
    }

    private void loadPark() {
        while (true) {
            String path = readTextOrCancel("File path (0 to cancel): ");

            if (path == null) {
                System.out.println("[INFO] Cancelled.");
                return;
            }

            ParkFileManager manager = new ParkFileManager();

            try {
                Park loadedPark = manager.load(path);
                this.park = loadedPark;
                System.out.println("[INFO] Park loaded successfully.");
                return;
            } catch (IOException e) {
                System.out.println("[ERROR] Could not load park data: " + e.getMessage());
                System.out.println("[INFO] Please try another path.");
            }
        }
    }

    // ------------------------------------------------------------
    // Selection helpers
    // ------------------------------------------------------------

    private Attraction selectAttraction() {
        while (true) {
            String id = readTextOrCancel("Attraction ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return null;
            }

            Attraction attraction = park.findAttraction(id);

            if (attraction != null) {
                return attraction;
            }

            System.out.println("[ERROR] Attraction " + id + " not found. Please try again.");
        }
    }

    private Staff selectStaff() {
        while (true) {
            String id = readTextOrCancel("Staff ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return null;
            }

            Staff staff = park.findStaff(id);

            if (staff != null) {
                return staff;
            }

            System.out.println("[ERROR] Staff " + id + " not found. Please try again.");
        }
    }

    private Visitor selectVisitor() {
        while (true) {
            String id = readTextOrCancel("Visitor ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return null;
            }

            Visitor visitor = park.findVisitor(id);

            if (visitor != null) {
                return visitor;
            }

            System.out.println("[ERROR] Visitor " + id + " not found. Please try again.");
        }
    }

    private Inspectable selectInspectable() {
        while (true) {
            String id = readTextOrCancel("Ride or toilet ID (0 to cancel): ");

            if (id == null) {
                System.out.println("[INFO] Cancelled.");
                return null;
            }

            Attraction attraction = park.findAttraction(id);

            if (attraction instanceof Ride) {
                return (Ride) attraction;
            }

            Toilet toilet = park.findToilet(id);

            if (toilet != null) {
                return toilet;
            }

            System.out.println("[ERROR] No inspectable object with ID " + id
                    + ". Please try again.");
        }
    }

    // ------------------------------------------------------------
    // Input helpers
    // ------------------------------------------------------------

    private String readTextOrCancel(String prompt) {
        String value = input.readNonEmptyString(prompt);

        if (value.equals("0")) {
            return null;
        }

        return value;
    }

    private Integer readIntOrCancel(String prompt, int min, int max) {
        while (true) {
            int value = input.readInt(prompt, 0, max);

            if (value == 0) {
                return null;
            }

            if (value >= min) {
                return Integer.valueOf(value);
            }

            System.out.println("[ERROR] Value must be between "
                    + min + " and " + max + ".");
        }
    }

    private String readGenderOrCancel(String prompt) {
        while (true) {
            String value = readTextOrCancel(prompt);

            if (value == null) {
                return null;
            }

            String normalized = value.toUpperCase();

            if (normalized.equals("M") || normalized.equals("F")) {
                return normalized;
            }

            System.out.println("[ERROR] Gender must be M or F.");
        }
    }

    private String readTicketTypeOrCancel() {
        while (true) {
            System.out.println("Ticket types:");
            System.out.println("1. Adult");
            System.out.println("2. Student");
            System.out.println("3. Senior");
            System.out.println("4. Child");
            System.out.println("0. Cancel");

            int choice = input.readInt("Choose ticket type: ", 0, 4);

            if (choice == 0) {
                return null;
            }
            if (choice == 1) {
                return "Adult";
            }
            if (choice == 2) {
                return "Student";
            }
            if (choice == 3) {
                return "Senior";
            }
            if (choice == 4) {
                return "Child";
            }

            System.out.println("[ERROR] Please choose a valid ticket type.");
        }
    }

    private Boolean readYesNoOrCancel(String prompt) {
        while (true) {
            String answer = input.readNonEmptyString(prompt);

            if (answer.equals("0")) {
                return null;
            }

            if (answer.equalsIgnoreCase("y")
                    || answer.equalsIgnoreCase("yes")) {
                return Boolean.TRUE;
            }

            if (answer.equalsIgnoreCase("n")
                    || answer.equalsIgnoreCase("no")) {
                return Boolean.FALSE;
            }

            System.out.println("[ERROR] Please enter y, n, or 0 to cancel.");
        }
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
}
