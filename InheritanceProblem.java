/*
 * Problem: Inheritance — Employee Salary System
 *
 * Create a base class Employee with fields name and baseSalary, and a
 * method calculateSalary() that returns the base salary.
 *
 * Create two subclasses that inherit from Employee:
 *   1. Manager   — adds a bonus; calculateSalary() returns base + bonus.
 *   2. Developer — adds overtime hours and an hourly rate;
 *                  calculateSalary() returns base + (overtime * rate).
 *
 * Both subclasses should reuse the parent constructor using super(),
 * override calculateSalary(), and print their details using a
 * displayDetails() method inherited from Employee.
 *
 * In main(), create one Manager and one Developer and display their
 * names and calculated salaries.
 */

class Employee {
    String name;
    double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class Manager extends Employee {
    double bonus;

    Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return baseSalary + bonus;
    }
}

class Developer extends Employee {
    int overtimeHours;
    double hourlyRate;

    Developer(String name, double baseSalary, int overtimeHours, double hourlyRate) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return baseSalary + (overtimeHours * hourlyRate);
    }
}

public class InheritanceProblem {
    public static void main(String[] args) {
        Manager manager = new Manager("Arjun", 80000, 15000);
        Developer developer = new Developer("Priya", 60000, 10, 500);

        System.out.println("Manager Details:");
        manager.displayDetails();

        System.out.println("\nDeveloper Details:");
        developer.displayDetails();
    }
}
