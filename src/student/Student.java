package student;

import java.util.ArrayList;
import java.util.List;

public class Student {
	private String email, password, name;
    private int semester;
    private List<String> registeredCourses;
   
    public Student(String email, String password, String name, int semester) {
        this.email = email;
        this.password = password;
        this.name = name;
        this.semester = semester;
        this.registeredCourses = new ArrayList<>();
    }
   
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getName() { return name; }
    public int getSemester() { return semester; }
    public List<String> getRegisteredCourses() { return registeredCourses; }
   
    public boolean registerCourse(String courseCode) {
        if (!registeredCourses.contains(courseCode)) {
            registeredCourses.add(courseCode);
            return true;
        }
        return false;
    }
   
    public boolean dropCourse(String courseCode) {
        return registeredCourses.remove(courseCode);
    }
}
