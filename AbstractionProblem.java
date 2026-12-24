/*
 * Problem: Employee Salary Calculation using Abstraction
 *
 * Create an abstract class Employee with:
 *   - fields: name, id
 *   - a concrete method displayDetails()
 *   - an abstract method calculateSalary()
 *
 * Create two subclasses:
 *   1. FullTimeEmployee - salary = monthly salary + bonus
 *   2. PartTimeEmployee - salary = hours worked * hourly rate
 *
 * In main(), create objects of both subclasses using Employee references
 * and print their details along with their calculated salaries.
 */

abstract class Employee {
    protected String name;
    protected int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Concrete method - shared by all employees
    void displayDetails() {
        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);
    }

    // Abstract method - every subclass must implement it
    abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;
    private double bonus;

    FullTimeEmployee(String name, int id, double monthlySalary, double bonus) {
        super(name, id);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return monthlySalary + bonus;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class AbstractionProblem {
    public static void main(String[] args) {
        Employee fullTime = new FullTimeEmployee("Nithin", 101, 50000, 5000);
        Employee partTime = new PartTimeEmployee("Arun", 102, 80, 400);

        fullTime.displayDetails();
        System.out.println("Salary      : Rs. " + fullTime.calculateSalary());

        System.out.println();

        partTime.displayDetails();
        System.out.println("Salary      : Rs. " + partTime.calculateSalary());
    }
}
