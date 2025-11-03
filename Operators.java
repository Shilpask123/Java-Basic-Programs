public class Operators {
    public static void main(String[] args){
        int a=5;
        int b=10;

        System.out.println("Arithmatic Operator:");
        System.out.println("a+b= "+(a+b));
        System.out.println("a-b= "+(a-b));
        System.out.println("a*b= "+(a*b));
        System.out.println("b/a= "+(b/a));
        System.out.println("--------------");
        System.out.println("Assignment Operator:");
        System.out.println("a+=7= "+ (a+=7));
        System.out.println("b+=10= "+(b+=10));
        System.out.println("--------------");
        System.out.println("Comparison Operator:");
        System.out.println("a==b ?" +(a==b));
        System.out.println("a>=b ?" +(a>=b));
        System.out.println("a<=b ?" +(a<=b));
        System.out.println("a==b ?" +(a==b));
        System.out.println("5!=6 ?" +(5!=5));
        System.out.println("--------------");
        System.out.println("Logical Operator:");
        System.out.println("And Operator: a>10 && b>5= " +(a>10&&b>5));
        System.out.println("OR Operator: a>10 || b>5= " +(a>10||b>5));
    }
}
