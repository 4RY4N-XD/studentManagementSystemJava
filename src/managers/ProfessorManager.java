package managers;

import java.util.Map;
import java.util.Scanner;
import professor.Professor;
import student.Student;
import feedback.Feedback;
import java.util.List;


public class ProfessorManager {
    private final Scanner scanner;
    private final Map<String, Professor> professors;
    private final Map<String, Student> students;
    private final List<Feedback<?>> feedbackList;


    public ProfessorManager(Map<String, Professor> professors, Map<String, Student> students,
            List<Feedback<?>> feedbackList, Scanner scanner) {
    		this.professors = professors;
    		this.students = students;
    		this.feedbackList = feedbackList;
    		this.scanner = scanner;
    }

    public String login() {
        try {
            System.out.print("Professor Email: ");
            String email = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (professors.containsKey(email) && professors.get(email).getPassword().equals(password)) {
                System.out.println("Login successful!");
                return email;
            } else {
                System.out.println("Login failed!");
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error during login: " + e.getMessage());
            return null;
        }
    }

    public void viewCourses(String profEmail) {
        try {
            Professor professor = professors.get(profEmail);
            if (professor == null) {
                System.out.println("Professor not found.");
                return;
            }

            if (professor.getAssignedCourses().isEmpty()) {
                System.out.println("No courses assigned.");
            } else {
                professor.getAssignedCourses().forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error viewing courses: " + e.getMessage());
        }
    }

    public void viewCourseStudents(String profEmail) {
        try {
            Professor professor = professors.get(profEmail);
            if (professor == null) {
                System.out.println("Professor not found.");
                return;
            }

            System.out.print("Enter course code: ");
            String courseId = scanner.nextLine();

            if (!professor.getAssignedCourses().contains(courseId)) {
                System.out.println("You don't teach this course!");
                return;
            }

            System.out.println("\n=== STUDENTS IN " + courseId + " ===");
            boolean found = false;
            for (Student student : students.values()) {
                if (student.getRegisteredCourses().contains(courseId)) {
                    System.out.println(student.getName());
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No students registered.");
            }
        } catch (Exception e) {
            System.out.println("Error viewing course students: " + e.getMessage());
        }
    }
    
    //feedback
    public void viewFeedback(String profEmail) {
        Professor professor = professors.get(profEmail);
        System.out.print("Enter course code to view feedback: ");
        String courseCode = scanner.nextLine();

        if (!professor.getAssignedCourses().contains(courseCode)) {
            System.out.println("You don't teach this course!");
            return;
        }

        System.out.println("\n=== FEEDBACK FOR " + courseCode + " ===");
        boolean found = false;
        for (Feedback<?> fb : feedbackList) {
            if (fb.getCourseCode().equals(courseCode)) {
                System.out.println(fb);
                found = true;
            }
        }
        if (!found) System.out.println("No feedback available.");
    }
    
    //main controller
    public void professorMenu(String profEmail) {
        int choice = 0;
        do {
            try {
                System.out.println("\n===== Professor Dashboard =====");
                System.out.println("1. View My Courses");
                System.out.println("2. View Students in a Course");
                System.out.println("3. Exit");
                System.out.println("4. View Feedback for a Course");
                System.out.print("Enter your choice: ");

                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.println("\n=== Your Assigned Courses ===");
                        viewCourses(profEmail);
                        break;

                    case 2:
                        viewCourseStudents(profEmail);
                        break;

                    case 3:
                        System.out.println("Logging out... Goodbye!");
                        break;

                    case 4:
                        viewFeedback(profEmail);
                        break;
                        
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        } while (choice != 3);
    }
}