package feedback;

public class Feedback<T> {
    private final String studentEmail;
    private final String courseCode;
    private final T content;

    public Feedback(String studentEmail, String courseCode, T content) {
        this.studentEmail = studentEmail;
        this.courseCode = courseCode;
        this.content = content;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public T getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "From: " + studentEmail + " | " + content.toString();
    }
}