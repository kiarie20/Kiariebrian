import java.util.Scanner;

public class Q1a_ConsoleInputOutput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== CONSOLE OUTPUT ===");
        System.out.print("Enter your full name: ");
        String fullName = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        System.out.print("Enter your height in meters: ");
        double height = input.nextDouble();

        System.out.println("\nWelcome " + fullName + "! You are " + age
                + " years old and " + height + " meters tall.");

        input.close();
    }
}
