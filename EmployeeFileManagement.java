import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

class Employee {
    int employeeId;
    String name;
    String department;
    double salary;

    Employee(int employeeId, String name, String department, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.printf("Salary: Rs. %.2f%n", salary);
    }
}

public class Q25_EmployeeFileManagement {
    private static final String FILE_NAME = "employees.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter employee name: ");
            String name = sc.nextLine();

            System.out.print("Enter department: ");
            String department = sc.nextLine();

            System.out.print("Enter salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (salary < 0) {
                throw new IllegalArgumentException("Salary cannot be negative.");
            }

            Employee employee = new Employee(id, name, department, salary);

            // Write employee fields using FileOutputStream.
            try (DataOutputStream out =
                    new DataOutputStream(new FileOutputStream(FILE_NAME))) {
                out.writeInt(employee.employeeId);
                out.writeUTF(employee.name);
                out.writeUTF(employee.department);
                out.writeDouble(employee.salary);
            }
            System.out.println("\nEmployee data saved successfully.");

            // Read employee fields using FileInputStream.
            try (DataInputStream in =
                    new DataInputStream(new FileInputStream(FILE_NAME))) {
                Employee saved = new Employee(
                    in.readInt(), in.readUTF(), in.readUTF(), in.readDouble()
                );
                System.out.println("\nEmployee details retrieved from file:");
                saved.display();
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input: enter numeric values for ID and salary.");
        } catch (IllegalArgumentException e) {
            System.out.println("Input error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File-related error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
