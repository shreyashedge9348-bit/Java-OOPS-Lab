import java.util.Scanner;

class Employee {
    protected String name;
    protected double basicSalary;

    Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }
}

class Manager extends Employee {
    private double bonus;

    Manager(String name, double basicSalary, double bonus) {
        super(name, basicSalary);
        this.bonus = bonus;
    }

    void displaySalary() {
        System.out.println("Manager name: " + name);
        System.out.printf("Basic salary: Rs. %.2f%n", basicSalary);
        System.out.printf("Bonus: Rs. %.2f%n", bonus);
        System.out.printf("Total salary: Rs. %.2f%n", basicSalary + bonus);
    }
}

public class Q14_EmployeeManagerInheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter manager name: ");
        String name = sc.nextLine();
        System.out.print("Enter basic salary: ");
        double basic = sc.nextDouble();
        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();

        Manager manager = new Manager(name, basic, bonus);
        manager.displaySalary();
        sc.close();
    }
}
