import java.util.Scanner;

public class Q4b_NumberGuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int randomNumber = (int) (Math.random() * 50) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("=== NUMBER GUESSING GAME ===");
        System.out.println("I have chosen a number between 1 and 50. Guess it!");

        while (guess != randomNumber) {
            attempts++;
            System.out.print("Guess #" + attempts + ": ");
            guess = input.nextInt();

            if (guess < randomNumber) {
                System.out.println("Too low!");
            } else if (guess > randomNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! The number was " + randomNumber + ".");
                System.out.println("You took " + attempts + " attempts.");
            }
        }

        input.close();
    }
}
20
