import java.util.Scanner;

public class Q4c_MenuDrivenCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        double num1, num2, result;

        do {
            System.out.println("\n=== SIMPLE CALCULATOR ===");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter first number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = input.nextDouble();
                    result = num1 + num2;
                    System.out.println("Result: " + num1 + " + " + num2 + " = " + result);
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = input.nextDouble();
                    result = num1 - num2;
                    System.out.println("Result: " + num1 + " - " + num2 + " = " + result);
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = input.nextDouble();
                    result = num1 * num2;
                    System.out.println("Result: " + num1 + " * " + num2 + " = " + result);
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = input.nextDouble();

                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed.");
                    } else {
                        result = num1 / num2;
                        System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the calculator!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);

        input.close();
    }
}
