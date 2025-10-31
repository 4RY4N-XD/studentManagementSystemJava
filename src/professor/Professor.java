package professor;

import java.util.ArrayList;
import java.util.List;

public class Professor {
	private String email, password, name, department;
    private List<String> assignedCourses;
	private String code;
   
    public Professor(String email, String password, String name, String department, String code) {
        this.email = email;
        this.password = password;
        this.name = name;
        this.department = department;
        this.code = code;
        this.assignedCourses = new ArrayList<>();
    }
   
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public List<String> getAssignedCourses() { return assignedCourses; }
   
    public void assignCourse(String courseCode) {
        if (!assignedCourses.contains(courseCode)) {
            assignedCourses.add(courseCode);
        }
    }
}
