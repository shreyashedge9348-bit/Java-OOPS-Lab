interface Payroll {
    double calculateSalary();
    double calculateTax();
    double calculateNetSalary();
    void displayPayroll();
}

abstract class PayrollEmployee implements Payroll {
    protected String name;
    protected double grossSalary;

    PayrollEmployee(String name, double grossSalary) {
        this.name = name;
        this.grossSalary = grossSalary;
    }

    public double calculateNetSalary() {
        return calculateSalary() - calculateTax();
    }

    public void displayPayroll() {
        System.out.println("\nEmployee: " + name);
        System.out.printf("Gross salary: Rs. %.2f%n", calculateSalary());
        System.out.printf("Tax: Rs. %.2f%n", calculateTax());
        System.out.printf("Net salary: Rs. %.2f%n", calculateNetSalary());
    }
}

class PermanentEmployee extends PayrollEmployee {
    PermanentEmployee(String name, double monthlySalary) {
        super(name, monthlySalary);
    }
    public double calculateSalary() { return grossSalary; }
    public double calculateTax() { return calculateSalary() * 0.10; }
}

class ContractEmployee extends PayrollEmployee {
    ContractEmployee(String name, double contractAmount) {
        super(name, contractAmount);
    }
    public double calculateSalary() { return grossSalary; }
    public double calculateTax() { return calculateSalary() * 0.05; }
}

class PartTimeEmployee extends PayrollEmployee {
    private int hours;
    private double hourlyRate;

    PartTimeEmployee(String name, int hours, double hourlyRate) {
        super(name, 0);
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }
    public double calculateSalary() { return hours * hourlyRate; }
    public double calculateTax() { return calculateSalary() * 0.02; }
}

public class Q22_EmployeePayrollInterface {
    public static void main(String[] args) {
        Payroll[] employees = {
            new PermanentEmployee("Asha", 50000),
            new ContractEmployee("Ravi", 40000),
            new PartTimeEmployee("Neha", 80, 300)
        };

        // Interface references call the correct implementation at runtime.
        for (Payroll employee : employees) {
            employee.displayPayroll();
        }
    }
}
