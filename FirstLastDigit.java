import java.util.Scanner;

public class Q06_FirstLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a five-digit number: ");
        int number = sc.nextInt();

        int n = Math.abs(number);
        if (n < 10000 || n > 99999) {
            System.out.println("Invalid input. Please enter exactly five digits.");
        } else {
            int lastDigit = n % 10;
            int firstDigit = n;
            while (firstDigit >= 10) {
                firstDigit /= 10;
            }
            System.out.println("First digit = " + firstDigit);
            System.out.println("Last digit = " + lastDigit);
        }
        sc.close();
    }
}
