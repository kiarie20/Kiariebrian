import java.util.Scanner;

public class Q2b_RelationalLogicalOperators {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== NUMBER COMPARISON ===");
        System.out.print("Enter first number: ");
        int first = input.nextInt();

        System.out.print("Enter second number: ");
        int second = input.nextInt();

        System.out.println(first + " is greater than " + second + ": " + (first > second));
        System.out.println(first + " is less than " + second + ": " + (first < second));
        System.out.println(first + " is equal to " + second + ": " + (first == second));
        System.out.println("Both numbers are even: " + (first % 2 == 0 && second % 2 == 0));
        System.out.println("At least one number is positive: " + (first > 0 || second > 0));

        input.close();
    }
}
