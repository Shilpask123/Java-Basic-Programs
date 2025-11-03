//Write a method isEven(int num) that returns true if the number is even, otherwise false
import java.util.*;
public class ExOFMethodEvenNum {
    public static boolean isEven(int num)
    {
//        if(num%2==0)
//        {
//            return true;
//        }
//        else
//        {
//            return false;
//        }
        //OR
        return num % 2 == 0;
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Even Number:");
        int n=sc.nextInt();
        boolean ans=isEven(n);
        System.out.println("You Entered: "+ans);

    }
}
