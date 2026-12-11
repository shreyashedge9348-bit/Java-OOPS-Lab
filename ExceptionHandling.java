import java.util.Scanner;

public class Q23_ExceptionHandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int a = Integer.parseInt(sc.nextLine());

            System.out.print("Enter second number: ");
            int b = Integer.parseInt(sc.nextLine());

            System.out.println("Division result = " + (a / b));

            int[] values = {10, 20, 30, 40, 50};
            System.out.print("Enter array index (0 to 4): ");
            int index = Integer.parseInt(sc.nextLine());
            System.out.println("Array element = " + values[index]);

        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: Cannot divide by zero.");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Please enter valid integers.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Index is outside the array.");
        } finally {
            sc.close();
            System.out.println("Program execution completed.");
        }
    }
}
