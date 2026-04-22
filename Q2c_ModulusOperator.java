import java.util.Scanner;

public class Q2c_ModulusOperator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== EVEN/ODD CHECKER ===");
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number % 2 == 0) {
            System.out.println(number + " is EVEN");
        } else {
            System.out.println(number + " is ODD");
        }

        if (number % 5 == 0) {
            System.out.println(number + " is divisible by 5");
        } else {
            System.out.println(number + " is NOT divisible by 5");
        }

        System.out.println(number + " divided by 3 gives remainder: " + (number % 3));

        input.close();
    }
}
