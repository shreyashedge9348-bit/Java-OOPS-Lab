import java.util.Scanner;

interface CalculateResult {
    int calculateTotal();
    double calculatePercentage();
    String calculateGrade();
}

class Student implements CalculateResult {
    private String name;
    private int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public int calculateTotal() {
        int total = 0;
        for (int mark : marks) total += mark;
        return total;
    }

    public double calculatePercentage() {
        return (double) calculateTotal() / (marks.length * 100) * 100;
    }

    public String calculateGrade() {
        double p = calculatePercentage();
        if (p >= 90) return "A+";
        if (p >= 80) return "A";
        if (p >= 70) return "B";
        if (p >= 60) return "C";
        if (p >= 40) return "D";
        return "Fail";
    }

    void display() {
        System.out.println("Student name: " + name);
        System.out.println("Total marks: " + calculateTotal() + " / " + (marks.length * 100));
        System.out.printf("Percentage: %.2f%%%n", calculatePercentage());
        System.out.println("Grade: " + calculateGrade());
    }
}

public class Q16_CalculateResultInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of subjects must be positive.");
            sc.close();
            return;
        }

        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks (0-100) for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks.");
                sc.close();
                return;
            }
        }

        Student student = new Student(name, marks);
        student.display();
        sc.close();
    }
}
