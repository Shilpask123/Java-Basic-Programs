//Find the sum of all numbers in an integer array.
public class ExOfSumOfArray {
    public static void main(String args[])
    {
        int n[]={3,6,7,4,2};
        int sum=0;
        for(int i=0; i<n.length;i++)
        {
          sum = sum + n[i];
        }
        System.out.println("Sum of all the number in an array: "+sum);
    }
}
