import java.util.Scanner;

public class Distance {
    static class Distance {
        private int feet;
        private int inches;

        Distance() {
            this(0, 0);
        }

        Distance(int feet, int inches) {
            int totalInches = feet * 12 + inches;
            this.feet = totalInches / 12;
            this.inches = totalInches % 12;
        }

        void get_value(int feet, int inches) {
            int totalInches = feet * 12 + inches;
            this.feet = totalInches / 12;
            this.inches = totalInches % 12;
        }

        void show_distance() {
            System.out.println(feet + " feet " + inches + " inches");
        }

        double convert_centi() {
            return (feet * 12 + inches) * 2.54;
        }

        void display() {
            System.out.printf("Distance in centimeters = %.2f cm%n", convert_centi());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter feet and inches for first distance: ");
        Distance d1 = new Distance(sc.nextInt(), sc.nextInt());

        System.out.print("Enter feet and inches for second distance: ");
        Distance d2 = new Distance(sc.nextInt(), sc.nextInt());

        System.out.print("First distance: ");
        d1.show_distance();
        d1.display();

        System.out.print("Second distance: ");
        d2.show_distance();
        d2.display();

        sc.close();
    }
}
