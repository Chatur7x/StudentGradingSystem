package com.grading.utils;

import java.util.Scanner;

/**
 * 🛡️ Data Validation: Concept: Defensive Programming
 * ⚠️ Exception Handling: Concept: try-catch blocks
 */
public class Validator {
    private static final Scanner scanner = new Scanner(System.in);

    public static String getValidID() {
        while (true) {
            String id = scanner.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("❌ ERROR: ID cannot be empty. Please enter again.");
            } else {
                return id;
            }
        }
    }

    public static String getValidName() {
        while (true) {
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("❌ ERROR: Name cannot be empty. Please enter again.");
            } else if (!name.matches("[a-zA-Z\\s]+")) {
                System.out.println("❌ ERROR: Name can only contain letters and spaces.");
            } else {
                return name;
            }
        }
    }

    public static double getValidGrade() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                double grade = Double.parseDouble(input);
                if (grade >= 0 && grade <= 100) {
                    return grade;
                } else {
                    System.out.println("❌ ERROR: Grade must be between 0 and 100. Please try again.");
                }
            } catch (NumberFormatException e) {
                // Concept: Exception Handling (try-catch)
                System.out.println("❌ ERROR: Invalid numeric input. Please enter a double (e.g., 85.5).");
            }
        }
    }

    public static String getValidSubject() {
        while (true) {
            String subject = scanner.nextLine().trim();
            if (subject.isEmpty()) {
                System.out.println("❌ ERROR: Subject name cannot be empty.");
            } else if (!subject.matches("[a-zA-Z0-9\\s\\-\\#\\+]+")) {
                System.out.println("❌ ERROR: Subject contains invalid characters.");
            } else {
                return subject;
            }
        }
    }
    public static int getValidMenuChoice(int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.println("❌ ERROR: Choice out of range (" + min + "-" + max + ").");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ ERROR: Please enter a numeric choice.");
            }
        }
    }
}
