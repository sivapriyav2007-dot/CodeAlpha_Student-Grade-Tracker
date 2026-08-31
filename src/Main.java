import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GradeTracker tracker = new GradeTracker();

        System.out.println("===== STUDENT GRADE TRACKER =====");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i = 1; i <= n; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Name : ");
            String name = sc.nextLine();

            System.out.print("Mark : ");
            double grade = sc.nextDouble();
            sc.nextLine();

            tracker.addStudent(name, grade);

        }

        tracker.displayReport();

        sc.close();
    }
}
