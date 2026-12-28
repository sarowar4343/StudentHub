import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student student = new Student("Sarowar");
        String  choice;

        do{
            IO.println("====Student Hub====");
            IO.println("1. Add Course");
            IO.println("2. Add Assignment");
            IO.println("3. View Report Card");
            IO.println("4. Quit");
            choice = sc.nextLine();


            try {
                switch (choice) {
                    case "1":
                        addCourse(sc, student);
                        break;
                    case "2":
                        addGrade(sc, student);
                        break;
                    case "3":
                        IO.println(student.getReportCard());
                        break;
                    case "4":
                        IO.println("Good Bye!");
                        break;
                    default:
                        IO.println("Please Choice 1 to 4");
                }
            }catch(NumberFormatException e){
                IO.println("Please enter a valid number!");
            }catch(IllegalArgumentException e){
                IO.println("Error: " + e.getMessage());
            }
         } while(!choice.equals("4"));
    }

    static void addCourse(Scanner sc, Student student) {
       IO.println("Course Code: ");
       String code = sc.nextLine();
       IO.println("Course Name: ");
       String name = sc.nextLine();
       IO.println("Course Credits");
       int credits = Integer.parseInt(sc.nextLine());

       student.addCourse(new Course(code, name, credits));
       IO.println("Course Added!");
    }

    static void addGrade(Scanner sc, Student student) {
        IO.println("Course Code: ");
        Course course = student.findCourse(sc.nextLine());
        if (course == null) {
            throw new IllegalArgumentException("Course not found!");
        }
        IO.println("Title: ");
        String title = sc.nextLine();
        IO.println("Points Earned: ");
        double pointsEarned = Double.parseDouble(sc.nextLine());
        IO.println("Points Possible: ");
        double pointsPossible = Double.parseDouble(sc.nextLine());

        course.addAssignment(title, pointsEarned, pointsPossible);
        IO.println("Course Added!");

    }
}