package com.grading.services;

import com.grading.models.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 🧱 Multi-Class Architecture: Separation of Concerns
 * This class handles business logic for the system.
 */
public class GradingService {
    private List<Student> students; // Concept: Collections Framework (ArrayList)

    public GradingService() {
        this.students = new ArrayList<>();
    }

    public GradingService(List<Student> students) {
        this.students = new ArrayList<>(students);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * 👤 Student Management: Add/Update/Delete
     * Prevent duplicate IDs (Concept: Iteration/Search)
     */
    public boolean addStudent(Student student) {
        if (findStudentById(student.getId()).isPresent()) {
            return false; // Duplicate ID
        }
        students.add(student);
        return true;
    }

    public boolean removeStudent(String id) {
        return students.removeIf(s -> s.getId().equals(id));
    }

    /**
     * 🔍 Search System: Concept: Linear Search (loops)
     */
    public Optional<Student> findStudentById(String id) {
        // Concept: Java Streams (Modern Feature)
        return students.stream()
                .filter(s -> s.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public List<Student> searchByName(String namePart) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(namePart.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * 📊 Sorting & Ranking: Concept: Comparator Interface, Collections.sort(), Lambdas
     */
    public void sortByGPA() {
        students.sort((a, b) -> Double.compare(b.calculateGPA(), a.calculateGPA())); // Rank by highest GPA first
    }

    public void sortByName() {
        students.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
    }

    /**
     * 📈 Statistics & Analytics: Concept: Loops / Streams / Aggregation
     */
    public double getSystemAverageGPA() {
        return students.stream()
                .mapToDouble(Student::calculateGPA)
                .average()
                .orElse(0.0);
    }

    public Student getTopStudent() {
        return students.stream()
                .max((a, b) -> Double.compare(a.calculateGPA(), b.calculateGPA()))
                .orElse(null);
    }

    public Student getLowestStudent() {
        return students.stream()
                .min((a, b) -> Double.compare(a.calculateGPA(), b.calculateGPA()))
                .orElse(null);
    }

    /**
     * 🔁 Java Streams: Filtering by GPA
     */
    public List<Student> filterByMinimumGPA(double minGPA) {
        return students.stream()
                .filter(s -> s.calculateGPA() >= minGPA)
                .collect(Collectors.toList());
    }
}
