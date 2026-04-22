import java.util.Scanner;

public class Q3b_TaxCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== TAX CALCULATOR ===");
        System.out.print("Enter gender (M/F): ");
        char gender = input.next().toUpperCase().charAt(0);

        System.out.print("Enter monthly salary: ");
        double salary = input.nextDouble();

        double taxRate = 0.0;
        String genderText = "";

        if (gender == 'M') {
            genderText = "Male";
            if (salary < 30000) {
                taxRate = 0.10;
            } else {
                taxRate = 0.15;
            }
        } else if (gender == 'F') {
            genderText = "Female";
            if (salary < 25000) {
                taxRate = 0.08;
            } else {
                taxRate = 0.12;
            }
        } else {
            System.out.println("Invalid gender entered.");
            input.close();
            return;
        }

        double taxAmount = salary * taxRate;
        double netSalary = salary - taxAmount;

        System.out.println("Gender: " + genderText);
        System.out.printf("Salary: KES %.2f%n", salary);
        System.out.printf("Tax (%.0f%%): KES %.2f%n", taxRate * 100, taxAmount);
        System.out.printf("Net Salary: KES %.2f%n", netSalary);

        input.close();
    }
}
