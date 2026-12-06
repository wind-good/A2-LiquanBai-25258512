/**
 * Creates the common sample park used by both the interactive system
 * and the eight-part demonstration.
 */
public class SampleData {

    public static Park createPark() {
        Park park = new Park();
        park.setLogEnabled(false);

        Staff staff1 = new Staff("1001", "Alice", 30, "F",
                "Ride Operator", "0400000001", "alice@example.com");
        Staff staff2 = new Staff("1002", "Tom", 28, "M",
                "Show Operator", "0400000002", "tom@example.com");
        Staff staff3 = new Staff("1003", "Sara", 27, "F",
                "Ride Operator", "0400000003", "sara@example.com");
        Staff staff4 = new Staff("1004", "Mike", 32, "M",
                "Ride Operator", "0400000004", "mike@example.com");
        Staff staff5 = new Staff("1005", "Emma", 29, "F",
                "Show Operator", "0400000005", "emma@example.com");
        Staff staff6 = new Staff("1006", "Jack", 35, "M",
                "Ride Operator", "0400000006", "jack@example.com");
        Staff staff7 = new Staff("1007", "Lily", 26, "F",
                "Inspector", "0400000007", "lily@example.com");
        Staff staff8 = new Staff("1008", "Noah", 31, "M",
                "Maintenance", "0400000008", "noah@example.com");
        Staff staff9 = new Staff("1009", "Olivia", 33, "F",
                "Inspector", "0400000009", "olivia@example.com");

        Visitor visitor1 = new Visitor("2001", "Bob", 22, "M", "Adult", "09:00-12:00");
        Visitor visitor2 = new Visitor("2002", "Cindy", 19, "F", "Student", "09:00-12:00");
        Visitor visitor3 = new Visitor("2003", "David", 25, "M", "Adult", "12:00-15:00");
        Visitor visitor4 = new Visitor("2004", "Eva", 30, "F", "Adult", "12:00-15:00");
        Visitor visitor5 = new Visitor("2005", "Frank", 17, "M", "Student", "09:00-12:00");
        Visitor visitor6 = new Visitor("2006", "Grace", 65, "F", "Senior", "15:00-18:00");
        Visitor visitor7 = new Visitor("2007", "Henry", 8, "M", "Child", "09:00-12:00");
        Visitor visitor8 = new Visitor("2008", "Ivy", 28, "F", "Adult", "15:00-18:00");
        Visitor visitor9 = new Visitor("2009", "Jack", 35, "M", "Adult", "18:00-21:00");
        Visitor visitor10 = new Visitor("2010", "Kelly", 12, "F", "Child", "12:00-15:00");

        Ride ride1 = new Ride("3001", "Thunder Coaster", 2);
        Show show1 = new Show("3002", "Magic Show", 10);
        Ride ride2 = new Ride("3003", "Ferris Wheel", 4);
        Show show2 = new Show("3004", "Acrobatics Show", 8);
        Ride ride3 = new Ride("3005", "Log Flume", 3);
        Ride ride4 = new Ride("3006", "Carousel", 6);

        Toilet toilet1 = new Toilet("4001", "Main Toilet");
        Toilet toilet2 = new Toilet("4002", "South Toilet");
        Toilet toilet3 = new Toilet("4003", "North Toilet");
        Toilet toilet4 = new Toilet("4004", "Family Toilet");

        ride1.setLogEnabled(false);
        show1.setLogEnabled(false);
        ride2.setLogEnabled(false);
        show2.setLogEnabled(false);
        ride3.setLogEnabled(false);
        ride4.setLogEnabled(false);

        park.addStaff(staff1);
        park.addStaff(staff2);
        park.addStaff(staff3);
        park.addStaff(staff4);
        park.addStaff(staff5);
        park.addStaff(staff6);
        park.addStaff(staff7);
        park.addStaff(staff8);
        park.addStaff(staff9);

        park.addVisitor(visitor1);
        park.addVisitor(visitor2);
        park.addVisitor(visitor3);
        park.addVisitor(visitor4);
        park.addVisitor(visitor5);
        park.addVisitor(visitor6);
        park.addVisitor(visitor7);
        park.addVisitor(visitor8);
        park.addVisitor(visitor9);
        park.addVisitor(visitor10);

        park.addAttraction(ride1);
        park.addAttraction(show1);
        park.addAttraction(ride2);
        park.addAttraction(show2);
        park.addAttraction(ride3);
        park.addAttraction(ride4);

        park.addToilet(toilet1);
        park.addToilet(toilet2);
        park.addToilet(toilet3);
        park.addToilet(toilet4);

        ride1.assignOperator(staff1);
        show1.assignOperator(staff2);
        ride2.assignOperator(staff3);
        show2.assignOperator(staff5);
        ride3.assignOperator(staff4);
        ride4.assignOperator(staff6);

        ride1.addVisitor(visitor1);
        ride1.addVisitor(visitor2);

        show1.addVisitor(visitor3);
        show1.addVisitor(visitor4);
        show1.addVisitor(visitor1);

        ride2.addVisitor(visitor5);
        ride2.addVisitor(visitor6);

        show2.addVisitor(visitor7);

        ride3.addVisitor(visitor8);
        ride3.addVisitor(visitor9);

        ride4.addVisitor(visitor10);

        park.setLogEnabled(true);
        for (Attraction attraction : park.getAllAttractions()) {
            attraction.setLogEnabled(true);
        }

        return park;
    }
}
