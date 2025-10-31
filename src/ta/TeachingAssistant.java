package ta;

import student.Student;
import java.util.HashMap;
import java.util.Map;

public class TeachingAssistant extends Student {
    private final Map<String, Map<String, Integer>> courseGrades; // courseCode -> (studentEmail -> grade)

    public TeachingAssistant(String email, String password, String name, int semester) {
        super(email, password, name, semester);
        this.courseGrades = new HashMap<>();
    }

    public void assignGrade(String courseCode, String studentEmail, int grade) {
        try {
            if (courseCode == null || studentEmail == null) {
                System.out.println("Course code or student email cannot be null.");
                return;
            }
            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade. Must be between 0 and 100.");
                return;
            }

            courseGrades.putIfAbsent(courseCode, new HashMap<>());
            courseGrades.get(courseCode).put(studentEmail, grade);
            System.out.println("Grade assigned: " + studentEmail + " -> " + grade + " in " + courseCode);
        } catch (Exception e) {
            System.out.println("Error assigning grade: " + e.getMessage());
        }
    }

    public void viewGrades(String courseCode) {
        try {
            if (courseCode == null || courseCode.isEmpty()) {
                System.out.println("Course code cannot be empty.");
                return;
            }

            if (!courseGrades.containsKey(courseCode)) {
                System.out.println("No grades recorded for " + courseCode);
                return;
            }

            System.out.println("Grades for " + courseCode + ":");
            courseGrades.get(courseCode).forEach((email, grade) ->
                System.out.println(email + " -> " + grade)
            );
        } catch (Exception e) {
            System.out.println("Error viewing grades: " + e.getMessage());
        }
    }

    public void viewStudentGrade(String courseCode, String studentEmail) {
        try {
            if (courseCode == null || studentEmail == null) {
                System.out.println("Course code or student email cannot be null.");
                return;
            }

            if (courseGrades.containsKey(courseCode) && courseGrades.get(courseCode).containsKey(studentEmail)) {
                int grade = courseGrades.get(courseCode).get(studentEmail);
                System.out.println(studentEmail + " has grade " + grade + " in " + courseCode);
            } else {
                System.out.println("No grade found for " + studentEmail + " in " + courseCode);
            }
        } catch (Exception e) {
            System.out.println("Error viewing student grade: " + e.getMessage());
        }
    }
}