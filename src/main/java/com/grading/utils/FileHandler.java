package com.grading.utils;

import com.grading.models.Student;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 💾 File Handling Concepts:
 * Basic: FileWriter / BufferedReader
 * Advanced: Serialization
 */
public class FileHandler {
    private static final String CSV_FILE = "students.csv";
    private static final String SER_FILE = "students.ser";

    /**
     * 📝 Save to CSV: Concept: FileWriter / BufferedReader
     * String parsing (split())
     */
    public static void saveToCSV(List<Student> students) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CSV_FILE))) {
            for (Student s : students) {
                StringBuilder sb = new StringBuilder();
                sb.append(s.getId()).append(";").append(s.getName());
                for (Map.Entry<String, Double> entry : s.getGrades().entrySet()) {
                    sb.append(";").append(entry.getKey()).append(":").append(entry.getValue());
                }
                writer.println(sb.toString());
            }
        } catch (IOException e) {
            System.out.println("❌ ERROR: Failed to save students to CSV: " + e.getMessage());
        }
    }

    public static List<Student> loadFromCSV() {
        List<Student> students = new ArrayList<>();
        File file = new File(CSV_FILE);
        if (!file.exists()) return students;

        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(";");
                if (parts.length >= 2) {
                    Student s = new Student(parts[0], parts[1]);
                    for (int i = 2; i < parts.length; i++) {
                        String[] gradePart = parts[i].split(":");
                        if (gradePart.length == 2) {
                            try {
                                s.addGrade(gradePart[0], Double.parseDouble(gradePart[1]));
                            } catch (NumberFormatException nfe) {
                                // Skip malformed grade
                            }
                        }
                    }
                    students.add(s);
                }
            }
        } catch (IOException e) {
            System.out.println("❌ ERROR: Failed to load students from CSV: " + e.getMessage());
        }
        return students;
    }

    /**
     * 💾 Serialization: Concept: implements Serializable, ObjectOutputStream
     */
    public static void serializeStudents(List<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SER_FILE))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("❌ ERROR: Failed to serialize students: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Student> deserializeStudents() {
        File file = new File(SER_FILE);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SER_FILE))) {
            return (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("❌ ERROR: Failed to deserialize students: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
