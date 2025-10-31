package course;

public class Course {
	private String code, title;
    private int credits, semester;
   
    public Course(String code, String title, int credits, int semester) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.semester = semester;
    }
   
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public int getSemester() { return semester; }


}
