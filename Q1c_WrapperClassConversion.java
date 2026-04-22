import javax.swing.JOptionPane;

public class Q1c_WrapperClassConversion {
    public static void main(String[] args) {
        String num1Str = JOptionPane.showInputDialog("Enter first number:");
        String num2Str = JOptionPane.showInputDialog("Enter second number:");

        int num1 = Integer.parseInt(num1Str);
        int num2 = Integer.parseInt(num2Str);

        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;

        String quotientText;
        if (num2 != 0) {
            quotientText = "Quotient: " + (num1 / num2);
        } else {
            quotientText = "Quotient: Cannot divide by zero";
        }

        JOptionPane.showMessageDialog(null,
                "=== ARITHMETIC CALCULATOR ===\n"
                        + "First number: " + num1 + "\n"
                        + "Second number: " + num2 + "\n"
                        + "Sum: " + sum + "\n"
                        + "Difference: " + difference + "\n"
                        + "Product: " + product + "\n"
                        + quotientText);
    }
}
