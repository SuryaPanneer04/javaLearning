package Month1.Week1.Operators;

public class Assignment {
    public static void main(String[] args) {
        int a,b,c;
        a=10;
        b=20;
        c=30;
        System.out.println("Assignment Operator :");
        a+=b;
        System.out.println("Addition :"+ a);
        a-=c;
        System.out.println("Subraction"+ a);
        a*=b*c;
        System.out.println("Multiplecation"+a);
        a|=c+b;
        System.out.println("Bitwise:"+a);
        a^=b;
        System.out.println("Cap:"+a);
        a>>=b;
        System.out.println(a);
        a<<=b;
        System.out.println(a);
    }
}
