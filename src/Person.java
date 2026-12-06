/**
 * Represents a person in the theme park.
 * This class stores the information shared by staff and visitors.
 */
public abstract class Person {

    private String id;
    private String name;
    private int age;
    private String gender;

    public Person(String id, String name, int age, String gender) {
        if (!isNumeric(id)) {
            throw new IllegalArgumentException("ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be greater than zero.");
        }
        if (gender == null) {
            throw new IllegalArgumentException("Gender must be M or F.");
        }

        String normalizedGender = gender.trim().toUpperCase();

        if (!normalizedGender.equals("M") && !normalizedGender.equals("F")) {
            throw new IllegalArgumentException("Gender must be M or F.");
        }

        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = normalizedGender;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    /**
     * Checks whether a string contains only the digits 0-9.
     */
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
        return "ID: " + id
                + ", Name: " + name
                + ", Age: " + age
                + ", Gender: " + gender;
    }
}
