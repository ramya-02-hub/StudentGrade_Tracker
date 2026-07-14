import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Summary Report");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Roll Number: ");
                    int rollNo = sc.nextInt();

                    int[] marks = new int[5];

                    System.out.println("Enter Marks for 5 Subjects:");

                    for (int i = 0; i < 5; i++) {
                        System.out.print("Subject " + (i + 1) + ": ");
                        marks[i] = sc.nextInt();
                    }

                    Student student = new Student(name, rollNo, marks);
                    students.add(student);

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:

                    if (students.isEmpty()) {
                        System.out.println("No Students Available!");
                    } else {
                        for (Student s : students) {
                            s.displayStudent();
                        }
                    }
                    break;

                case 3:

                    if (students.isEmpty()) {
                        System.out.println("No Data Available!");
                    } else {

                        int count = students.size();
                        double totalAverage = 0;

                        for (Student s : students) {
                            totalAverage += s.average;
                        }

                        System.out.println("\n===== SUMMARY REPORT =====");
                        System.out.println("Total Students : " + count);
                        System.out.printf("Class Average  : %.2f\n",
                                totalAverage / count);
                    }
                    break;

                case 4:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
} 