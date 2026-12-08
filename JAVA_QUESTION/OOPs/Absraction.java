package JAVA_QUESTION.OOPs;

public class Absraction {
    public static void main(String[] args) {
        // Use the Animal reference, but create a MyDog object
        Animal dog = new MyDog(); 
        
        dog.makeSound(); // Calls the overridden method in MyDog
        dog.sleep();     // Calls the regular method inherited from Animal






        // interface examples 

        Payment myPayment = new CreaditCard();

        myPayment.pay(500.23);
    }
}




// using Abstract classes
abstract class Animal {
    // 1. Abstract method: No body, ends with a semicolon.
    // Forces every subclass to provide its own sound.
    abstract void makeSound();

    // 2. Concrete (regular) method: Placed outside makeSound(), has a body.
    void sleep() {
        System.out.println("ZZZzzzzz.... sleeping....");
    }
}

class MyDog extends Animal {
    // Providing the required implementation for the abstract method
    @Override
    void makeSound() {
        System.out.println("Bho bho bho bho....");
    }
}



// using interfaces


interface Payment {
    void pay(double amount);// implicitly abstract 

}


class CreaditCard implements Payment{
    @Override
    public void pay(double amount){
        System.out.println("Paid $  " + amount + "   using CreaditCard   ");
    }
}