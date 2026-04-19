package com.grading.models;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 👤 Student Management Concept: OOP (Classes & Objects)
 * This class demonstrates encapsulation, private fields, and getters/setters.
 */
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private Map<String, Double> grades; // Concept: HashMap (Subject -> Grade)

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new HashMap<>(); // Concept: Collections Framework
    }

    // Concept: Encapsulation (Getters and Setters)
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Map<String, Double> getGrades() { return new HashMap<>(grades); }

    /**
     * 📚 Subject & Grade Management: Add/Update grades
     */
    public void addGrade(String subject, double grade) {
        this.grades.put(subject, grade);
    }

    public void removeGrade(String subject) {
        this.grades.remove(subject);
    }

    /**
     * 🧮 GPA Calculation: Mathematical Operations & Methods
     * Concept: Loops (for-each) to iterate grades
     */
    public double calculateGPA() {
        if (grades.isEmpty()) return 0.0;
        
        double total = 0;
        for (double grade : grades.values()) {
            total += grade;
        }
        return total / grades.size(); // Simple average GPA
    }

    /**
     * 🎓 Grade Classification: Conditional Statements (if-else)
     */
    public String getGradeClassification() {
        double average = calculateGPA();
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        return "F (Fail)";
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | GPA: %.2f (%s)", 
            id, name, calculateGPA(), getGradeClassification());
    }
}
