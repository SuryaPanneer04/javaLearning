package Month1.Week1.Operators;


public class Arithmetic {

    public static void main(String[] args) {
        
        int a =10, b=20, c =30;
        int result ;
         result = a+b+c;
        System.out.println("Addition :"+ result );
        result = a-c;
        System.out.println("Subraction :"+result);
        result = a*b*c;
        System.out.println("Multiplecation :"+result);
        result = b/c;
        System.out.println("Division:"+ result);
        result = a++;
        System.out.println("Increment: "+result);
        result = b--;
        System.out.println("Decrement : "+result);
        result = b % a;
        System.out.println("Modules: "+result);
    }

}
