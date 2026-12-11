import java.util.Scanner;

public class Q01_SumOfDigits {
    static class Sum {
        private int number;

        Sum(int number) {
            this.number = number;
        }

        int calculateSum() {
            int n = Math.abs(number);
            int sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            return sum; // The sum of digits of 0 is 0.
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        Sum obj = new Sum(number);
        System.out.println("Sum of digits = " + obj.calculateSum());
        sc.close();
    }
}
