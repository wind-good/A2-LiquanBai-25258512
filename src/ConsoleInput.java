import java.util.Scanner;

/**
 * Handles console input safely.
 */
public class ConsoleInput {

    private final Scanner scanner;

    public ConsoleInput() {
        this.scanner = new Scanner(System.in);
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();

            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("[INPUT] Please enter a valid number.");
            }
        }
    }

    public int readInt(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);

            if (value >= min && value <= max) {
                return value;
            }

            System.out.println("[INPUT] Please enter a number between "
                    + min + " and " + max + ".");
        }
    }

    public String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("[INPUT] Input cannot be empty.");
                continue;
            }

            if (line.contains("|")) {
                System.out.println("[INPUT] Input cannot contain | because it is used as the file separator.");
                continue;
            }

            return line;
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();

            if (line.equalsIgnoreCase("y") || line.equalsIgnoreCase("yes")) {
                return true;
            }

            if (line.equalsIgnoreCase("n") || line.equalsIgnoreCase("no")) {
                return false;
            }

            System.out.println("[INPUT] Please enter y or n.");
        }
    }

    public void close() {
        scanner.close();
    }
}
