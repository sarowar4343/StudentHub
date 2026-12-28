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
}
