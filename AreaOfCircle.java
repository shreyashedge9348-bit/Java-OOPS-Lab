import java.util.Scanner;

public class Q10_AreaOfCircle {
    static class Circle {
        final double pi = 3.14159;
        double r;
        double a;

        Circle(double radius) {
            r = radius;
        }

        void cal_area() {
            a = pi * r * r;
        }

        void display() {
            System.out.printf("Area of circle = %.2f%n", a);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        if (radius < 0) {
            System.out.println("Radius cannot be negative.");
        } else {
            Circle c = new Circle(radius);
            c.cal_area();
            c.display();
        }
        sc.close();
    }
}
