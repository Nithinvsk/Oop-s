/*
 * Problem: Student Marks using Encapsulation
 *
 * Create a class Student with private fields:
 *   - name (String)
 *   - rollNumber (int)
 *   - marks (double)
 *
 * Provide public getter methods for all fields and setter
 * methods with validation:
 *   - setName(name)         - accept only a non-empty name
 *   - setRollNumber(roll)   - accept only a positive roll number
 *   - setMarks(marks)       - accept only marks between 0 and 100
 *
 * Add a method getGrade() that returns:
 *   "A" for marks >= 90, "B" for >= 75, "C" for >= 60,
 *   "D" for >= 40, otherwise "F".
 *
 * In main(), create a student, try setting invalid marks,
 * then set valid marks and print the student details with grade.
 */

class Student {
    private String name;
    private int rollNumber;
    private double marks;

    Student(String name, int rollNumber, double marks) {
        setName(name);
        setRollNumber(rollNumber);
        setMarks(marks);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Invalid name");
        }
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        if (rollNumber > 0) {
            this.rollNumber = rollNumber;
        } else {
            System.out.println("Invalid roll number");
        }
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks: " + marks + " (must be 0-100)");
        }
    }

    public String getGrade() {
        if (marks >= 90) return "A";
        if (marks >= 75) return "B";
        if (marks >= 60) return "C";
        if (marks >= 40) return "D";
        return "F";
    }
}

public class EncapsulationStudentProblem {
    public static void main(String[] args) {
        Student s = new Student("Nithin", 231, 85);

        s.setMarks(120);   // invalid, rejected
        s.setMarks(92);    // valid

        System.out.println("Name: " + s.getName());
        System.out.println("Roll Number: " + s.getRollNumber());
        System.out.println("Marks: " + s.getMarks());
        System.out.println("Grade: " + s.getGrade());
    }
}
