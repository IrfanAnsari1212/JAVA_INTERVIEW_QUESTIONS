package JAVA_QUESTION.OOPs;

public class Inheritance {
    public static void main(String[] args) {
         

        Car Suzuki = new Car();

        Suzuki.start();
        Suzuki.opentrunc();
    }
}

class Vehicle {
    int speed = 60;

    public void start() {
        System.out.println("Vehicle starting...");
    }

}


class Car extends Vehicle{
    void opentrunc(){
        System.out.println("trunck Openned...");


    }
}