package managers;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import admin.Admin;
import course.Course;
import professor.Professor;
import student.Student;
import interfaces.IAdminManager;

public class AdminManager implements IAdminManager {
    private final Scanner scanner;
    private final Map<String, Student> students;
    private final Map<String, Professor> professors;
    private final Map<String, Admin> admins;
    private final List<Course> courses;

    public AdminManager(Map<String, Student> students, Map<String, Professor> professors,
                        Map<String, Admin> admins, List<Course> courses, Scanner scanner) {
        this.students = students;
        this.professors = professors;
        this.admins = admins;
        this.courses = courses;
        this.scanner = scanner;
    }

    public String login() {
        try {
            System.out.print("Admin Email: ");
            String email = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (admins.containsKey(email) && admins.get(email).getPassword().equals(password)) {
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

    @Override
    public void viewAllStudents() {
        try {
            if (students.isEmpty()) {
                System.out.println("No students registered.");
                return;
            }
            for (Student s : students.values()) {
                System.out.println(s.getName() + " | " + s.getEmail());
            }
        } catch (Exception e) {
            System.out.println("Error viewing students: " + e.getMessage());
        }
    }

    @Override
    public void addNewCourse() {
        try {
            System.out.print("Course Code: ");
            String code = scanner.nextLine();
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.print("Credits: ");
            int credits = Integer.parseInt(scanner.nextLine());
            System.out.print("Semester: ");
            int sem = Integer.parseInt(scanner.nextLine());

            courses.add(new Course(code, title, credits, sem));
            System.out.println("Course added.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please enter valid integers for credits and semester.");
        } catch (Exception e) {
            System.out.println("Error adding course: " + e.getMessage());
        }
    }

    @Override
    public void assignProfessor() {
        try {
            System.out.print("Professor Email: ");
            String profEmail = scanner.nextLine();
            System.out.print("Course Code: ");
            String courseCode = scanner.nextLine();

            Professor professor = professors.get(profEmail);
            if (professor != null) {
                professor.assignCourse(courseCode);
                System.out.println("Professor assigned!");
            } else {
                System.out.println("Professor not found!");
            }
        } catch (Exception e) {
            System.out.println("Error assigning professor: " + e.getMessage());
        }
    }

    public void adminMenu() {
        int choice = 0;
        do {
            try {
                System.out.println("\n===== Admin Dashboard =====");
                System.out.println("1. View All Students");
                System.out.println("2. Add New Course");
                System.out.println("3. Assign Professor to Course");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.println("\n=== Registered Students ===");
                        viewAllStudents();
                        break;

                    case 2:
                        System.out.println("\n=== Add New Course ===");
                        addNewCourse();
                        break;

                    case 3:
                        System.out.println("\n=== Assign Professor ===");
                        assignProfessor();
                        break;

                    case 4:
                        System.out.println("Exiting Admin Panel...");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        } while (choice != 4);
    }
}