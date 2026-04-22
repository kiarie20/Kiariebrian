import java.util.Scanner;

public class Q5b_LinearSearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = {23, 45, 12, 67, 34, 89, 56, 78, 90, 33};
        int comparisons = 0;
        int foundIndex = -1;

        System.out.println("=== LINEAR SEARCH ===");
        System.out.print("Array: [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.print("Enter number to search: ");
        int key = input.nextInt();

        for (int i = 0; i < numbers.length; i++) {
            comparisons++;
            if (numbers[i] == key) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {
            System.out.println(key + " found at index " + foundIndex);
        } else {
            System.out.println("Element not found");
        }

        System.out.println("Total comparisons: " + comparisons);

        input.close();
    }
}
