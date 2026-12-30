import java.util.Scanner;

class Employee {
    int id;
    String name;
    double basicSalary;

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    double calculateHRA() {
        return basicSalary * 0.20;
    }

    double calculateDA() {
        return basicSalary * 0.10;
    }

    double calculatePF() {
        return basicSalary * 0.12;
    }

    double calculateGross() {
        return basicSalary + calculateHRA() + calculateDA();
    }

    double calculateNet() {
        return calculateGross() - calculatePF();
    }

    void displaySalary() {
        System.out.println("\nEmployee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + calculateHRA());
        System.out.println("DA: " + calculateDA());
        System.out.println("PF: " + calculatePF());
        System.out.println("Gross Salary: " + calculateGross());
        System.out.println("Net Salary: " + calculateNet());
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Basic Salary: ");
        double salary = sc.nextDouble();

        if (salary < 0) {
            System.out.println("Invalid salary!");
        } else {
            Employee emp = new Employee(id, name, salary);
            emp.displaySalary();
        }

        sc.close();
    }
}
