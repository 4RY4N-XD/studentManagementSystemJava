package main;

import java.util.*;
import admin.Admin;
import course.Course;
import professor.Professor;
import student.Student;
import managers.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<String, Student> students = new HashMap<>();
    private static final Map<String, Professor> professors = new HashMap<>();
    private static final Map<String, Admin> admins = new HashMap<>();
    private static final List<Course> courses = new ArrayList<>();

    public static void main(String[] args) {
        MenuController menu = new MenuController(students, professors, admins, courses, scanner);
        menu.seedData();
        menu.showMainMenu();
    }
}
