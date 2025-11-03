//Create an array of 5 integers, input values using Scanner, and print them.
import java.util.*;
public class ExOfArrays {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an Array:");
        int size=sc.nextInt();
        int n[]=new int[size];
        for(int i = 0; i< size; i++)
        {
            System.out.println("Enter the value of n["+i+"]: ");
            n[i]=sc.nextInt();
        }
        System.out.println("Entered values are:");
        for(int i=0;i<size;i++)
        {
            System.out.println(n[i]);
        }
    }
}
