package util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Validator {
    private static final Scanner scanner = new Scanner(System.in);

    public static int intInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    public static String stringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    public static LocalDate dateInput(String prompt) {
        while (true) {
            System.out.print(prompt + " (YYYY-MM-DD): ");
            String line = scanner.nextLine().trim();
            try {
                return LocalDate.parse(line);
            } catch (DateTimeParseException e) {
                System.out.println("Enter date in format YYYY-MM-DD.");
            }
        }
    }

    public static String optionalStringInput(String prompt, String current) {
        System.out.print(prompt + " (press Enter to keep '" + current + "'): ");
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
            return current;
        }
        return line;
    }
}
