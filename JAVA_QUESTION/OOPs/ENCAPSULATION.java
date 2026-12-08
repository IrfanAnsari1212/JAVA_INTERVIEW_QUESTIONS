package JAVA_QUESTION.OOPs;
public class ENCAPSULATION {
    public static void main(String[] args) {
       
        
BankAccount Paisa = new BankAccount(1000);

        System.out.println("paisa in bank is:   "+  Paisa );


    }
}


class BankAccount {

    private  double balance;// private means hidden from outside classes

    public BankAccount(double initialBalance){
        if(initialBalance >= 0){
            this.balance = initialBalance;
        }
    }

    public  void deposit(double amaount){
        if(amaount >=0){
            balance += amaount;

        }
    }


    public double getBalance(){
        return  balance;
    }

    @Override
    public String toString(){
        return  String.valueOf(balance);
    }

}
