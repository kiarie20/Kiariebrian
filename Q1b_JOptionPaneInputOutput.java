import javax.swing.JOptionPane;

public class Q1b_JOptionPaneInputOutput {
    public static void main(String[] args) {
        String food = JOptionPane.showInputDialog("Enter your favorite food:");
        String color = JOptionPane.showInputDialog("Enter your favorite color:");

        JOptionPane.showMessageDialog(null,
                "Your favorite food is " + food + " and favorite color is " + color);
    }
}
