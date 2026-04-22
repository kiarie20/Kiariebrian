import java.util.Scanner;

public class Q5a_StudentMarksAnalysis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] marks = new int[8];

        int highest, lowest, sum = 0, passed = 0, failed = 0;

        System.out.println("=== STUDENT MARKS ANALYSIS ===");
        System.out.println("Enter marks for 8 students:");

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            marks[i] = input.nextInt();
        }

        highest = marks[0];
        lowest = marks[0];

        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }

            if (marks[i] >= 50) {
                passed++;
            } else {
                failed++;
            }
        }

        double average = (double) sum / marks.length;

        System.out.println("Highest mark: " + highest);
        System.out.println("Lowest mark: " + lowest);
        System.out.println("Sum of marks: " + sum);
        System.out.println("Average marks: " + average);
        System.out.println("Number of students who passed: " + passed);
        System.out.println("Number of students who failed: " + failed);

        System.out.println("Marks in reverse order:");
        for (int i = marks.length - 1; i >= 0; i--) {
            System.out.print(marks[i] + " ");
        }

        input.close();
    }
}
70
