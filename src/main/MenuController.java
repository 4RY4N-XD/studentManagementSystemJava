package main;

import java.util.*;
import admin.Admin;
import course.Course;
import professor.Professor;
import student.Student;
import managers.*;
import feedback.Feedback; 
import ta.TeachingAssistant;


public class MenuController {
    private final Scanner scanner;
    private final Map<String, Student> students;
    private final Map<String, Professor> professors;
    private final Map<String, Admin> admins;
    private final List<Course> courses;

    private final Map<String, TeachingAssistant> tas = new HashMap<>();

    private final List<Feedback<?>> feedbackList = new ArrayList<>();

    public MenuController(Map<String, Student> students, Map<String, Professor> professors,
                          Map<String, Admin> admins, List<Course> courses, Scanner scanner) {
        this.students = students;
        this.professors = professors;
        this.admins = admins;
        this.courses = courses;
        this.scanner = scanner;
    }

    public void seedData() {
        courses.add(new Course("CS101", "Java OOP", 2, 3));
        professors.put("pradeep@gsv.in", new Professor("pradeep@gsv.in", "password47", "Dr. Pradeep", "MATHS", "MT102"));
        professors.get("pradeep@gsv.in").assignCourse("MT102");
        students.put("aryan@gsv.in", new Student("aryan@gsv.in", "password47", "Aryan", 3));
        admins.put("admin@gsv.in", new Admin("admin@gsv.in", "admin123", "System Admin"));
        tas.put("ta@gsv.in", new TeachingAssistant("ta@gsv.in", "ta123", "TA Aryany", 3));
    }

    public void showMainMenu() {

    	StudentManager studentMgr = new StudentManager(students, courses, feedbackList, scanner);
        ProfessorManager profMgr = new ProfessorManager(professors, students, feedbackList, scanner);
        AdminManager adminMgr = new AdminManager(students, professors, admins, courses, scanner);
        TAManager taMgr = new TAManager(tas, scanner);
        
        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Student Login\n2. Student Signup\n3. Professor Login\n4. Admin Login\n5. Exit\n 6.TA");
            System.out.print("Choose: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    String email = studentMgr.login();
                    if (email != null)
                        studentMgr.studentMenu(email);  
                    break;
                case 2:
                    studentMgr.signup();
                    break;
                case 3:
                    String emailProfessor = profMgr.login();
                    if (emailProfessor != null)
                        profMgr.professorMenu(emailProfessor);
                    break;
                case 4:
                    adminMgr.login();
                    adminMgr.adminMenu();
                    break;
                case 5:
                    System.exit(0);
                    
                case 6:
                    String taEmail = taMgr.login();
                    if (taEmail != null)
                        taMgr.taMenu(taEmail);
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}