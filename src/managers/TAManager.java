package managers;

import java.util.Map;
import java.util.Scanner;
import ta.TeachingAssistant;

public class TAManager {
    private final Scanner scanner;
    private final Map<String, TeachingAssistant> tas;

    public TAManager(Map<String, TeachingAssistant> tas, Scanner scanner) {
        this.tas = tas;
        this.scanner = scanner;
    }

    public String login() {
        System.out.print("TA Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (tas.containsKey(email) && tas.get(email).getPassword().equals(password)) {
            System.out.println("Login successful!");
            return email;
        } else {
            System.out.println("Login failed!");
            return null;
        }
    }

    public void taMenu(String email) {
        TeachingAssistant ta = tas.get(email);
        int choice;
        do {
            System.out.println("\n===== TA Dashboard =====");
            System.out.println("1. Assign Grade");
            System.out.println("2. View Grades for a Course");
            System.out.println("3. View Specific Student Grade");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Course Code: ");
                    String course = scanner.nextLine();
                    System.out.print("Student Email: ");
                    String student = scanner.nextLine();
                    System.out.print("Grade: ");
                    int grade = Integer.parseInt(scanner.nextLine());
                    ta.assignGrade(course, student, grade);
                    break;
                case 2:
                    System.out.print("Course Code: ");
                    ta.viewGrades(scanner.nextLine());
                    break;
                case 3:
                    System.out.print("Course Code: ");
                    String c = scanner.nextLine();
                    System.out.print("Student Email: ");
                    String s = scanner.nextLine();
                    ta.viewStudentGrade(c, s);
                    break;
                case 4:
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }
}
