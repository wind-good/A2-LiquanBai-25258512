import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves and loads park data using a simple text file.
 */
public class ParkFileManager {

    public void save(Park park, String path) throws IOException {
        if (park == null) {
            System.out.println("[SAVE] Cannot save a null park.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {

            for (Staff staff : park.getAllStaff()) {
                writer.write("STAFF|"
                        + staff.getId() + "|"
                        + staff.getName() + "|"
                        + staff.getAge() + "|"
                        + staff.getGender() + "|"
                        + staff.getPosition() + "|"
                        + staff.getPhone() + "|"
                        + staff.getEmail());
                writer.newLine();
            }

            for (Visitor visitor : park.getAllVisitors()) {
                writer.write("VISITOR|"
                        + visitor.getId() + "|"
                        + visitor.getName() + "|"
                        + visitor.getAge() + "|"
                        + visitor.getGender() + "|"
                        + visitor.getTicketType() + "|"
                        + visitor.getEntryTime());
                writer.newLine();
            }

            for (Attraction attraction : park.getAllAttractions()) {
                String operatorId = "";

                if (attraction.getOperator() != null) {
                    operatorId = attraction.getOperator().getId();
                }

                String underInspection = "false";
                String lastResult = "N/A";
                String operational = "true";

                if (attraction instanceof Ride) {
                    Ride ride = (Ride) attraction;
                    underInspection = String.valueOf(ride.isUnderInspection());
                    lastResult = ride.getLastInspectionResult();
                    operational = String.valueOf(ride.isOperational());
                }

                writer.write("ATTRACTION|"
                        + attraction.getType() + "|"
                        + attraction.getId() + "|"
                        + attraction.getName() + "|"
                        + attraction.getMaxBatchSize() + "|"
                        + operatorId + "|"
                        + underInspection + "|"
                        + lastResult + "|"
                        + operational);
                writer.newLine();
            }

            for (Toilet toilet : park.getAllToilets()) {
                writer.write("TOILET|"
                        + toilet.getId() + "|"
                        + toilet.getName() + "|"
                        + toilet.isUnderInspection() + "|"
                        + toilet.getLastInspectionResult() + "|"
                        + toilet.isOperational());
                writer.newLine();
            }

            for (Attraction attraction : park.getAllAttractions()) {
                for (Visitor visitor : attraction.getWaitingVisitors()) {
                    writer.write("WAITING|"
                            + attraction.getId() + "|"
                            + visitor.getId());
                    writer.newLine();
                }
            }

            for (Attraction attraction : park.getAllAttractions()) {
                for (Visitor visitor : attraction.getVisitHistory()) {
                    writer.write("HISTORY|"
                            + attraction.getId() + "|"
                            + visitor.getId());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new IOException("Could not write file: " + path);
        }

        System.out.println("[SAVE] Park data saved to: "
                + new java.io.File(path).getAbsolutePath());
    }

    public Park load(String path) throws IOException {
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;

            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            throw new IOException("Could not read file: " + path);
        }

        Park park = new Park();

        // First pass: staff, visitors, attractions, toilets.
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();

            if (line.isEmpty()) {
                continue;
            }

            try {
                String[] parts = line.split("\\|", -1);

                if (parts[0].equals("STAFF")) {
                    if (parts.length != 8) {
                        System.out.println("[LOAD] Skipping invalid STAFF line " + (i + 1) + ".");
                        continue;
                    }

                    Staff staff = new Staff(
                            parts[1],
                            parts[2],
                            Integer.parseInt(parts[3]),
                            parts[4],
                            parts[5],
                            parts[6],
                            parts[7]
                    );
                    park.addStaff(staff);

                } else if (parts[0].equals("VISITOR")) {
                    if (parts.length != 7) {
                        System.out.println("[LOAD] Skipping invalid VISITOR line " + (i + 1) + ".");
                        continue;
                    }

                    Visitor visitor = new Visitor(
                            parts[1],
                            parts[2],
                            Integer.parseInt(parts[3]),
                            parts[4],
                            parts[5],
                            parts[6]
                    );
                    park.addVisitor(visitor);

                } else if (parts[0].equals("ATTRACTION")) {
                    if (parts.length != 9) {
                        System.out.println("[LOAD] Skipping invalid ATTRACTION line " + (i + 1) + ".");
                        continue;
                    }

                    String type = parts[1];
                    String id = parts[2];
                    String name = parts[3];
                    int maxBatchSize = Integer.parseInt(parts[4]);
                    String operatorId = parts[5];
                    boolean underInspection = Boolean.parseBoolean(parts[6]);
                    String lastResult = parts[7];
                    boolean operational = Boolean.parseBoolean(parts[8]);

                    Attraction attraction;

                    if (type.equals("Ride")) {
                        Ride ride = new Ride(id, name, maxBatchSize);
                        ride.restoreInspectionState(
                                underInspection,
                                lastResult,
                                operational
                        );
                        attraction = ride;
                    } else if (type.equals("Show")) {
                        attraction = new Show(id, name, maxBatchSize);
                    } else {
                        System.out.println("[LOAD] Unknown attraction type: " + type);
                        continue;
                    }

                    park.addAttraction(attraction);

                    if (!operatorId.isEmpty()) {
                        Staff operator = park.findStaff(operatorId);

                        if (operator != null) {
                            attraction.assignOperator(operator);
                        } else {
                            System.out.println("[LOAD] Operator " + operatorId + " not found.");
                        }
                    }

                } else if (parts[0].equals("TOILET")) {
                    if (parts.length != 6) {
                        System.out.println("[LOAD] Skipping invalid TOILET line " + (i + 1) + ".");
                        continue;
                    }

                    Toilet toilet = new Toilet(parts[1], parts[2]);
                    toilet.restoreInspectionState(
                            Boolean.parseBoolean(parts[3]),
                            parts[4],
                            Boolean.parseBoolean(parts[5])
                    );
                    park.addToilet(toilet);
                }

            } catch (Exception e) {
                System.out.println("[LOAD] Skipping line " + (i + 1)
                        + ": invalid data.");
            }
        }

        // Second pass: waiting lines and histories.
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();

            if (line.isEmpty()) {
                continue;
            }

            try {
                String[] parts = line.split("\\|", -1);

                if (parts[0].equals("WAITING")) {
                    if (parts.length != 3) {
                        System.out.println("[LOAD] Skipping invalid WAITING line " + (i + 1) + ".");
                        continue;
                    }

                    Attraction attraction = park.findAttraction(parts[1]);
                    Visitor visitor = park.findVisitor(parts[2]);

                    if (attraction != null && visitor != null) {
                        attraction.addVisitor(visitor);
                    } else {
                        System.out.println("[LOAD] Missing attraction or visitor for WAITING line "
                                + (i + 1) + ".");
                    }

                } else if (parts[0].equals("HISTORY")) {
                    if (parts.length != 3) {
                        System.out.println("[LOAD] Skipping invalid HISTORY line " + (i + 1) + ".");
                        continue;
                    }

                    Attraction attraction = park.findAttraction(parts[1]);
                    Visitor visitor = park.findVisitor(parts[2]);

                    if (attraction != null && visitor != null) {
                        attraction.recordVisit(visitor);
                    } else {
                        System.out.println("[LOAD] Missing attraction or visitor for HISTORY line "
                                + (i + 1) + ".");
                    }
                }

            } catch (Exception e) {
                System.out.println("[LOAD] Skipping line " + (i + 1)
                        + ": invalid data.");
            }
        }

        park.recalculateTotalServed();

        System.out.println("[LOAD] Loaded "
                + park.getStaffCount() + " staff, "
                + park.getRegisteredVisitorCount() + " visitors, "
                + park.getAttractionCount() + " attractions and "
                + park.getToiletCount() + " toilets.");

        return park;
    }
}
