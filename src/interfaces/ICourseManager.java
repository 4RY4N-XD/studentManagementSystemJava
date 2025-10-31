package interfaces;

public interface ICourseManager {
	void registerCourse(String studentEmail, String courseCode);
    void dropCourse(String studentEmail, String courseCode);
    void viewMyCourses(String studentEmail);
}
