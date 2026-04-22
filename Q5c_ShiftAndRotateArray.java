import java.util.Scanner;
import java.util.Arrays;

public class Q5c_ShiftAndRotateArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[6];

        System.out.println("=== ARRAY SHIFT AND ROTATE ===");
        System.out.println("Enter 6 integers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }

        System.out.println("Original array: " + Arrays.toString(arr));

        int[] rightShifted = new int[arr.length];
        rightShifted[0] = arr[arr.length - 1];
        for (int i = 1; i < arr.length; i++) {
            rightShifted[i] = arr[i - 1];
        }
        System.out.println("After right shift: " + Arrays.toString(rightShifted));

        int[] leftRotated = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            leftRotated[i] = arr[(i + 2) % arr.length];
        }
        System.out.println("After left rotate by 2: " + Arrays.toString(leftRotated));

        input.close();
    }
}
