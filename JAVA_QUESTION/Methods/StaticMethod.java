package JAVA_QUESTION.Methods;

public class StaticMethod {
    public static void main(String[] args) {
        

        // we can call square method without creating a new object --> MathHelper help = new Mathhelper();


       int result = MathHelper.square(5);
       System.out.println(result);


       
        // to use other methods of MathHelper class we have to create a new object --> MathHelper help = new Mathhelper();

        MathHelper help = new MathHelper();
        help.showInstanceValue();//10
    }
}


class MathHelper{

    //creating static method
    static  int square(int n){
        return n * n;
    }
    int instancevalue = 10;
    // creating a non static method 

    void showInstanceValue(){
        System.out.println(instancevalue);
    }

}