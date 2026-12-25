/*
Super has 3 uses in java:
1. Call the parent constructor(must be first line in child class constructor)
2. Call the overridden parent class method
3. Access the parent class variables

Cannot use super() and this() together in the same constructor as both need to be the first
line of a constructor
*/

class Vehicle {
    int maxSpeed = 120;

    Vehicle(String type) {
        System.out.printf("Parent class Vehicle constructor called with %s type \n", type);
    }

    void displayInfo() {
        System.out.println("Parent Vehicle class info");
    }
}

class Car extends Vehicle {
    int maxSpeed = 200; // Same variable name as parent (hides parent's maxSpeed)

    Car() {
        // USE 1: Call parent constructor (must be the FIRST line)
        super("Four-Wheeler");
        System.out.println("Car child class constructor called");
    }

    @Override
    void displayInfo() {
        // USE 2: Call parent's overridden method
        super.displayInfo();
        System.out.println("Child car class info");
    }

    void showSpeeds() {
        System.out.println("Car maxSpeed (this): " + this.maxSpeed);
        // USE 3: Access parent's hidden variable
        System.out.println("Vehicle maxSpeed (super): " + super.maxSpeed);
    }
}

public class SuperVehicle {
    public static void main(String[] args) {
        Car carObj = new Car();
        carObj.displayInfo();
        carObj.showSpeeds();

        System.out.println("*****Interesting block starts*****");
        // Interesting:
        Vehicle vehicleObj = new Car();
        // This calls maxSpeed of parent Vehicle class
        System.out.println(vehicleObj.maxSpeed);
        // This calls displayInfo of child Car class
        vehicleObj.displayInfo();
        /*
         * This is runtime polymorphism in play! variables are resolved at compile time
         * based on reference type while methods at runtime based on actual object type
         */
    }
}