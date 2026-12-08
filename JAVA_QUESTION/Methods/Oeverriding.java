package JAVA_QUESTION.Methods;

public class Oeverriding {
    public static void main(String[] args) {
        kuchhBHi janavar = new kuchhBHi();

        janavar.sleep();
    }
}


abstract class Animal{
    void sleep(){
        System.out.println("So gya Janvar...");
    }
public  void angree(){
    System.out.println("im angree..");
}
}

class kuchhBHi extends Animal{
    @Override

    
    void sleep(){
        System.out.println("yaha janvar soyega ");
    }
    }

