package JAVA_QUESTION.Methods;

class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
    // Overriding the parent's start() method
    @Override
    void start() {
        System.out.println("Car starts with a push button.");
    }
}

public class Oeverriding {
    public static void main(String[] args) {
        Vehicle myCar = new Car(); // Parent reference, Child object
        myCar.start();             // Output: Car starts with a push button.
    }
}
