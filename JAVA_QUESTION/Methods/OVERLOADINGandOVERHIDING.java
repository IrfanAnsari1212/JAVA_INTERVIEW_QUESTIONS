package JAVA_QUESTION.Methods;



class PARENT{
    //overloading : same name diff parameter


    void print(String msg){
        System.out.println("Parent String msg:  " + msg);
    }

    void print(int num){
        System.out.println("Parent int num: " + num);
    }


    // static method for method hiding

    static void info(){
        System.out.println("Parent static  info() ");
    }
}



class Child extends  PARENT{
    // Method Hiding (same static signature as Parent.info())
    static void info(){
        System.out.println("Child static info()");
    }
}





public class OVERLOADINGandOVERHIDING {
    public static void main(String[] args) {
        PARENT p = new  Child();
        // Overloading: compile time decides by argument type
        p.print("Hello"); // Parent String: Hello
        p.print(100);     // Parent int: 100


        // Method Hiding: decided by reference type "Parent", NOT "new Child()"
        PARENT.info();         // Parent static info()
        Child.info();     // Child static info()
    }
}
