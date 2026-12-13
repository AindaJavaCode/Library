package util;

import java.util.Scanner;

public final class InputUtils {

    private InputUtils() { }

    public static int readIntOnly(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();

            if (!input.matches("\\d+")) {
                System.out.println("Invalid input. Numbers only. Try again");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Number too large. Please enter a smaller number");
            }
        }
    }
}