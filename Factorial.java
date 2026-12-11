import java.util.Scanner;

public class Factorial {
    static class Factorial {
        private int number;

        Factorial(int number) {
            this.number = number;
        }

        long calculate() {
            if (number < 0) {
                throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
            }
            long result = 1;
            for (int i = 2; i <= number; i++) {
                result *= i;
            }
            return result;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer (up to 20): ");
        int n = sc.nextInt();

        if (n > 20) {
            System.out.println("Please enter a number from 0 to 20 (long range limit).");
        } else {
            try {
                Factorial f = new Factorial(n);
                System.out.println("Factorial = " + f.calculate());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }
}
