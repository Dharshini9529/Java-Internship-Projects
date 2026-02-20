import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();
            sc.nextLine();

            students.add(new Student(name, marks));
        }

        double total = 0;
        double highest = students.get(0).getMarks();
        double lowest = students.get(0).getMarks();

        for (Student s : students) {
            total += s.getMarks();
            if (s.getMarks() > highest) highest = s.getMarks();
            if (s.getMarks() < lowest) lowest = s.getMarks();
        }

        double average = total / students.size();

        System.out.println("\n===== STUDENT REPORT =====");
        for (Student s : students) {
            System.out.println("Name: " + s.getName() +
                    " | Marks: " + s.getMarks() +
                    " | Grade: " + s.getGrade());
        }

        System.out.println("\nAverage: " + average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);

        sc.close();
    }
}