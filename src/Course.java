import java.util.ArrayList;

public class Course {
    private String code;
    private String name;
    private int credits;
    private ArrayList<Assignment> assignments = new ArrayList<>();

    public Course(String code, String name, int credits) {
        if (code == null || code.isBlank() || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Code and Name are required");
        }
        if (credits < 1 || credits > 6){
            throw new IllegalArgumentException("Credits must be between 1 and 6");
        }
        this.code = code;
        this.name = name;
        this.credits = credits;
    }

    public void addAssignment(Assignment assignment) {
        this.assignments.add(assignment);
    }

    public void addAssignment(String title,double pointEarned, double pointsPossible) {
        this.assignments.add(new Assignment(title, pointEarned, pointsPossible));
    }

    public String getCode() {
        return code;
    }
    public String getName() {
        return name;
    }
    public int getCredits() {
        return credits;
    }

    public boolean hasGrades(){
        return !this.assignments.isEmpty();
    }

    public double getAverage(){
        if (!hasGrades()){
            return 0;
        }
        double earned = 0;
        double possible = 0;
        for (Assignment a : this.assignments){
            earned += a.getPointEarned();
            possible += a.getPointsPossible();
        }
        return earned / possible * 100;
    }

    public String getLetter(){
        double average = getAverage();
        if (average >= 90){
            return "A";
        } else if (average >= 80) {
            return "B";
        }else if (average >= 70) {
            return "C";
        }else if (average >= 60) {
            return "D";
        }
        return "F";
    }

    public double getGradePoints(){
        return switch (getLetter()) {
            case "A" -> 4.0;
            case "B" -> 3.0;
            case "C" -> 2.0;
            case "D" -> 1.0;
            default -> 0;
        };
    }

    public String getLabel(){
        var sb = new StringBuilder();
        sb.append(String.format("%s %s (%d credits)%n", this.code, this.name,this.credits));

        if (!hasGrades()){
            sb.append("     No Grades Yet\n");
            return sb.toString();
        }
        for (Assignment a : this.assignments){
            sb.append(" ").append(a.getLabel()).append("\n");
        }
        sb.append(String.format("   Average: %.1f%% %s%n", getAverage(), getLetter()));
        return sb.toString();
    }
}
