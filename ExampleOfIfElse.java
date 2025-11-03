import java.util.*;
public class ExampleOfIfElse {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Enter the number: ");
        n=sc.nextInt();
        if(n<0)
        {
            System.out.println("Entered number is Negative");
        } else if (n>0)
        {
            System.out.println("Entered number is Positive");
        }
            else
        {
            System.out.println("Entered number is Zero");

        }
            sc.close();
    }
}
