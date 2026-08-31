import java.util.ArrayList;

public class GradeTracker {

    private ArrayList<Student> students;

    public GradeTracker() {
        students = new ArrayList<>();
    }

    public void addStudent(String name, double grade) {
        students.add(new Student(name, grade));
    }

    public double getAverage() {

        double sum = 0;

        for(Student s : students) {
            sum += s.getGrade();
        }

        return sum / students.size();
    }

    public Student getHighest() {

        Student highest = students.get(0);

        for(Student s : students) {

            if(s.getGrade() > highest.getGrade()) {
                highest = s;
            }

        }

        return highest;
    }

    public Student getLowest() {

        Student lowest = students.get(0);

        for(Student s : students) {

            if(s.getGrade() < lowest.getGrade()) {
                lowest = s;
            }

        }

        return lowest;
    }

    public void displayReport() {

        System.out.println("\n========== STUDENT REPORT ==========");

        System.out.printf("%-20s %-10s\n", "Student", "Grade");

        for(Student s : students) {

            System.out.printf("%-20s %.2f\n",
                    s.getName(),
                    s.getGrade());

        }

        System.out.println("-------------------------------------");

        System.out.printf("Average Score : %.2f\n", getAverage());

        Student high = getHighest();
        Student low = getLowest();

        System.out.println("Highest Score : "
                + high.getName()
                + " (" + high.getGrade() + ")");

        System.out.println("Lowest Score : "
                + low.getName()
                + " (" + low.getGrade() + ")");
    }
}