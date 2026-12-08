package JAVA_QUESTION.Methods;

public class OverLoading {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println(calc.add(10,5,15 ));
        System.out.println(calc.add(14, 78));
        System.out.println(calc.add(10.00, 12.01));
    
    }
}


class Calculator {
    int add(int a, int b){
        return a + b;
    }


    int add(int a, int b, int c){
        return a + b + c;
    }
    
    double add(double a, double b){
        return a + b;
    }
    
    


    

}