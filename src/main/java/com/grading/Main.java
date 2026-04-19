package com.grading;

import com.grading.models.Student;
import com.grading.services.GradingService;
import com.grading.utils.FileHandler;
import com.grading.utils.Validator;
import java.util.List;
import java.util.Optional;

/**
 * 🧵 Menu-Driven Console UI: Concept: Loops (while), Switch-case, Scanner
 * This is the entry point of the Student Grading System.
 */
public class Main {
    private static GradingService service;

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("🎓 WELCOME TO STUDENT GRADING SYSTEM");
        System.out.println("=========================================");

        // Load data on startup (Advanced: File Handling)
        System.out.println("📂 Loading student data...");
        List<Student> loadedData = FileHandler.loadFromCSV();
        service = new GradingService(loadedData);
        System.out.println("✅ " + loadedData.size() + " students loaded.");

        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = Validator.getValidMenuChoice(0, 7);

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGrade();
                case 3 -> listStudents();
                case 4 -> searchStudent();
                case 5 -> showStatistics();
                case 6 -> saveAndExit();
                case 7 -> removeStudent();
                case 0 -> exit = true;
            }
        }
        System.out.println("👋 Thank you for using the system. Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. 👤 Add New Student");
        System.out.println("2. 📚 Add/Update Grade");
        System.out.println("3. 📋 List All Students (Ranked)");
        System.out.println("4. 🔍 Search Student (ID/Name)");
        System.out.println("5. 📊 View Class Statistics");
        System.out.println("6. 💾 Save to CSV & Binary");
        System.out.println("7. 🗑️ Delete Student");
        System.out.println("0. 🚪 Exit");
        System.out.print("👉 Choice: ");
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = Validator.getValidID();
        System.out.print("Enter Student Name: ");
        String name = Validator.getValidName();

        Student s = new Student(id, name);
        if (service.addStudent(s)) {
            System.out.println("✅ Student added successfully!");
        } else {
            System.out.println("❌ ERROR: Student with ID " + id + " already exists.");
        }
    }

    private static void addGrade() {
        System.out.print("Enter Student ID: ");
        String id = Validator.getValidID();
        Optional<Student> student = service.findStudentById(id);

        if (student.isPresent()) {
            System.out.print("Enter Subject: ");
            String subject = Validator.getValidSubject();
            System.out.print("Enter Grade (0-100): ");
            double grade = Validator.getValidGrade();
            student.get().addGrade(subject, grade);
            System.out.println("✅ Grade added!");
        } else {
            System.out.println("❌ ERROR: Student not found.");
        }
    }

    private static void listStudents() {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("ℹ️ No students in system.");
            return;
        }
        
        System.out.println("\n--- Student Rankings (By GPA) ---");
        service.sortByGPA();
        service.getAllStudents().forEach(System.out::println);
    }

    private static void searchStudent() {
        System.out.print("Search by (1. ID / 2. Name): ");
        int type = Validator.getValidMenuChoice(1, 2);

        if (type == 1) {
            System.out.print("Enter ID: ");
            String id = Validator.getValidID();
            service.findStudentById(id).ifPresentOrElse(
                System.out::println, 
                () -> System.out.println("❌ Not found.")
            );
        } else {
            System.out.print("Enter part of name: ");
            String name = Validator.getValidName();
            List<Student> results = service.searchByName(name);
            if (results.isEmpty()) {
                System.out.println("❌ No results found.");
            } else {
                results.forEach(System.out::println);
            }
        }
    }

    private static void showStatistics() {
        System.out.println("\n--- Class Analytics ---");
        System.out.printf("AVG System GPA: %.2f\n", service.getSystemAverageGPA());
        
        Student top = service.getTopStudent();
        if (top != null) System.out.println("🏆 Top Student: " + top);
        
        Student low = service.getLowestStudent();
        if (low != null) System.out.println("📉 Lowest Student: " + low);
    }

    private static void removeStudent() {
        System.out.print("Enter ID to delete: ");
        String id = Validator.getValidID();
        if (service.removeStudent(id)) {
            System.out.println("✅ Student removed.");
        } else {
            System.out.println("❌ ERROR: Student not found.");
        }
    }

    private static void saveAndExit() {
        System.out.println("💾 Saving data...");
        FileHandler.saveToCSV(service.getAllStudents());
        FileHandler.serializeStudents(service.getAllStudents());
        System.out.println("✅ Data saved to 'students.csv' and 'students.ser'.");
    }
}
