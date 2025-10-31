package managers;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import course.Course;
import student.Student;
import interfaces.ICourseManager;
import feedback.Feedback;
import java.util.ArrayList;


public class StudentManager implements ICourseManager {
    private final Scanner scanner;
    private final Map<String, Student> students;
    private final List<Course> courses;
    private int count = 0;
    
    private final List<Feedback<?>> feedbackList;


    public StudentManager(Map<String, Student> students, List<Course> courses,
            List<Feedback<?>> feedbackList, Scanner scanner) {
    		this.students = students;
    		this.courses = courses;
    		this.feedbackList = feedbackList;
    		this.scanner = scanner;
    }

    public String login() {
        try {
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (students.containsKey(email) && students.get(email).getPassword().equals(password)) {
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

    public void signup() {
        try {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (students.containsKey(email)) {
                System.out.println("Email already exists!");
                return;
            }

            students.put(email, new Student(email, password, name, 1));
            System.out.println("Signup successful.");
        } catch (Exception e) {
            System.out.println("Error during signup: " + e.getMessage());
        }
    }

    @Override
    public void registerCourse(String studentEmail, String courseCode) {
        try {
            Student student = students.get(studentEmail);
            if (student == null) {
                System.out.println("Student not found.");
                return;
            }

            if (count >= 7) {
                System.out.println("MAX course limit reached.");
                return;
            }

            if (student.registerCourse(courseCode)) {
                System.out.println("Registered successfully.");
                count++;
            } else {
                System.out.println("Already registered.");
            }
        } catch (Exception e) {
            System.out.println("Error during course registration: " + e.getMessage());
        }
    }

    @Override
    public void dropCourse(String studentEmail, String courseCode) {
        try {
            Student student = students.get(studentEmail);
            if (student == null) {
                System.out.println("Student not found.");
                return;
            }

            if (student.dropCourse(courseCode)) {
                System.out.println("Dropped " + courseCode);
            } else {
                System.out.println("Not registered for this course!");
            }
        } catch (Exception e) {
            System.out.println("Error during course drop: " + e.getMessage());
        }
    }

    @Override
    public void viewMyCourses(String studentEmail) {
        try {
            Student student = students.get(studentEmail);
            if (student == null) {
                System.out.println("Student not found.");
                return;
            }

            List<String> myCourses = student.getRegisteredCourses();
            if (myCourses.isEmpty()) {
                System.out.println("No courses registered.");
            } else {
                myCourses.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error viewing courses: " + e.getMessage());
        }
    }
    
    
    //feedback
    public void giveFeedback(String studentEmail) {
        System.out.print("Enter course code to give feedback: ");
        String courseCode = scanner.nextLine();

        Student student = students.get(studentEmail);
        if (!student.getRegisteredCourses().contains(courseCode)) {
            System.out.println("You are not registered for this course.");
            return;
        }

        System.out.print("Enter numeric rating (1–5 or press Enter to skip): ");
        String ratingInput = scanner.nextLine();
        if (!ratingInput.isEmpty()) {
            try {
                int rating = Integer.parseInt(ratingInput);
                if (rating >= 1 && rating <= 5) {
                    feedbackList.add(new Feedback<>(studentEmail, courseCode, rating));
                    System.out.println("Rating submitted.");
                } else {
                    System.out.println("Invalid rating. Must be between 1 and 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format.");
            }
        }

        System.out.print("Enter textual feedback (or press Enter to skip): ");
        String comment = scanner.nextLine();
        if (!comment.isEmpty()) {
            feedbackList.add(new Feedback<>(studentEmail, courseCode, comment));
            System.out.println("Comment submitted.");
        }
    }

    
    //mainController
    public void studentMenu(String studentEmail) {
        int choice = -1;
        do {
            try {
                System.out.println("\n===== Course Management Menu =====");
                System.out.println("1. Register a Course");
                System.out.println("2. Drop a Course");
                System.out.println("3. View My Courses");
                System.out.println("4. Exit");
                System.out.println("5. Give Feedback");
                System.out.print("Enter your choice: ");

                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter course code to register: ");
                        String regCode = scanner.nextLine();
                        registerCourse(studentEmail, regCode);
                        break;

                    case 2:
                        System.out.print("Enter course code to drop: ");
                        String dropCode = scanner.nextLine();
                        dropCourse(studentEmail, dropCode);
                        break;

                    case 3:
                        System.out.println("Your registered courses:");
                        viewMyCourses(studentEmail);
                        break;

                    case 4:
                        System.out.println("Exiting... Goodbye!");
                        break;

                    case 5:
                        giveFeedback(studentEmail);
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        } while (choice != 4);
    }
}