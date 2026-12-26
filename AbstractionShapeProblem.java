/*
 * Problem: Area and Perimeter of Shapes using Abstraction
 *
 * Create an abstract class Shape with:
 *   - an abstract method area()
 *   - an abstract method perimeter()
 *   - a concrete method display() that prints the shape name,
 *     its area, and its perimeter
 *
 * Create three subclasses:
 *   1. Circle    - area = pi * r * r,        perimeter = 2 * pi * r
 *   2. Rectangle - area = length * breadth,  perimeter = 2 * (length + breadth)
 *   3. Triangle  - area = 0.5 * base * height,
 *                  perimeter = side1 + side2 + side3
 *
 * In main(), store objects of all three subclasses in a Shape array
 * and display the details of each shape.
 */

abstract class Shape {
    protected String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();

    abstract double perimeter();

    void display() {
        System.out.println(name);
        System.out.printf("  Area      : %.2f%n", area());
        System.out.printf("  Perimeter : %.2f%n", perimeter());
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    private double length;
    private double breadth;

    Rectangle(double length, double breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double area() {
        return length * breadth;
    }

    @Override
    double perimeter() {
        return 2 * (length + breadth);
    }
}

class Triangle extends Shape {
    private double base;
    private double height;
    private double side1;
    private double side2;
    private double side3;

    Triangle(double base, double height, double side1, double side2, double side3) {
        super("Triangle");
        this.base = base;
        this.height = height;
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    double perimeter() {
        return side1 + side2 + side3;
    }
}

public class AbstractionShapeProblem {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(7),
            new Rectangle(10, 5),
            new Triangle(6, 4, 5, 6, 7)
        };

        for (Shape shape : shapes) {
            shape.display();
        }
    }
}
