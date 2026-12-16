package com.shadowfox.helpdesk.util;
import java.util.Scanner;

public final class InputValidator {
    private InputValidator() { }
    public static String readNonEmpty(Scanner in, String prompt) {
        while (true) { System.out.print(prompt); String s = in.nextLine().trim();
            if (!s.isEmpty()) return s; System.out.println("Input cannot be empty. Try again."); }
    }
    public static int readInt(Scanner in, String prompt) {
        while (true) { System.out.print(prompt); String s = in.nextLine().trim();
            try { return Integer.parseInt(s); } catch (NumberFormatException e) { System.out.println("Enter a valid whole number."); } }
    }
    public static int readIntInRange(Scanner in, String prompt, int min, int max) {
        while (true) { int n = readInt(in, prompt); if (n >= min && n <= max) return n;
            System.out.printf("Choose a number between %d and %d.%n", min, max); }
    }
    public static String readEmail(Scanner in, String prompt) {
        while (true) { String email = readNonEmpty(in, prompt);
            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) return email;
            System.out.println("Enter a valid email address."); }
    }
}
