/*
 * Problem: Inheritance - Vehicle System
 *
 * Create a base class Vehicle with fields brand and speed, and
 * methods start() and displayInfo().
 *
 * Create two subclasses that inherit from Vehicle:
 *   1. Car  - adds numberOfDoors; overrides start() to print a
 *             car-specific message.
 *   2. Bike - adds hasGear (boolean); overrides start() to print
 *             a bike-specific message.
 *
 * Both subclasses should reuse the parent constructor using
 * super() and inherit displayInfo() from Vehicle.
 *
 * In main(), create one Car and one Bike, start both, and
 * display their info.
 */

class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void start() {
        System.out.println(brand + " is starting...");
    }

    void displayInfo() {
        System.out.println("Brand: " + brand + ", Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    int numberOfDoors;

    Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    void start() {
        System.out.println(brand + " car started with a key turn.");
    }
}

class Bike extends Vehicle {
    boolean hasGear;

    Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    @Override
    void start() {
        System.out.println(brand + " bike started with a self-start.");
    }
}

public class InheritanceVehicleProblem {
    public static void main(String[] args) {
        Car car = new Car("Hyundai", 120, 4);
        Bike bike = new Bike("Royal Enfield", 100, true);

        car.start();
        car.displayInfo();
        System.out.println("Doors: " + car.numberOfDoors);

        bike.start();
        bike.displayInfo();
        System.out.println("Has gear: " + bike.hasGear);
    }
}
