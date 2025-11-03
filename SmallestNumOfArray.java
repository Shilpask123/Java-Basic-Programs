public class SmallestNumOfArray {
    public static void main(String[] args)
    {
        int a[]={12, 5, 8, 20, 3};
        int smallest=a[0];
        for(int i=0;i<a.length;i++)
        {
            if(a[i]<smallest)
            {
                smallest=a[i];
            }
        }
        System.out.println("Smallest Number of an Array is: "+smallest);
    }
}
