import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        int[] grades = new int[n];

        // Input student details
        for(int i = 0; i < n; i++) {

            System.out.print("Enter student name: ");
            names[i] = sc.next();

            System.out.print("Enter grade: ");
            grades[i] = sc.nextInt();
        }

        int sum = 0;
        int highest = grades[0];
        int lowest = grades[0];

        // Calculate results
        for(int i = 0; i < n; i++) {

            sum = sum + grades[i];

            if(grades[i] > highest) {
                highest = grades[i];
            }

            if(grades[i] < lowest) {
                lowest = grades[i];
            }
        }

        double average = sum / n;

        // Display report
        System.out.println("\nStudents Report");

        for(int i = 0; i < n; i++) {
            System.out.println(names[i] + " : " + grades[i]);
        }

        System.out.println("Average Grade: " + average);
        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);

        sc.close();
    }
}