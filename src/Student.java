import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<Course> courses = new ArrayList<>();

    public Student(String name){
        if(name == null || name.isEmpty()){
            throw new IllegalArgumentException("Student name cannot be null or empty");
        }
        this.name = name;
    }

    public void addCourse(Course course){
        if(findCourse(course.getCode()) != null){
            throw new IllegalArgumentException("Course with code " + course.getCode() + " already exists");
        }
        courses.add(course);
    }

    public Course findCourse(String code){
        for (Course c : courses) {
            if (c.getCode().equalsIgnoreCase(code)) {
                return c;
            }
        }
        return null;
    }

    public double getGpa(){
        double points = 0;
        int credits = 0;
        for (Course c : courses) {
            if(c.hasGrades()) {
                points += c.getGradePoints() * c.getCredits();
                credits += c.getCredits();
            }
            if(credits == 0){
                return 0;
            }
        }
        return points/credits;
    }

    public String getReportCard() {
        var sb = new StringBuilder();
        sb.append("\n===== REPORT CARD: ").append(this.name).append(" =====\n");
        for (Course c : this.courses) {
            sb.append(c.getLabel());
        }
        sb.append(String.format("GPA: %.2f%n", getGpa()));
        return sb.toString();
    }
}
