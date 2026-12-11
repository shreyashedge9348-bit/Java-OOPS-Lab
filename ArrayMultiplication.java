import java.util.Scanner;

public class Q09_ArrayMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] a = new int[n];
        long product = 1;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            a[i] = sc.nextInt();
            product *= a[i];
        }

        System.out.println("Multiplication of all array elements = " + product);
        sc.close();
    }
}
