public class SecondLargestNumOfArray {
    public static void main(String[] args)
    {
        int size,temp;
        int a[] = {15, 42, 7, 89, 32};
        size= a.length;

        for(int i=0;i<size;i++)
        {
            for(int j=i+1;j<size;j++)
            {
                if(a[i]>a[j])
                {
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        System.out.println("Largest Number is: "+a[size-1]);
        System.out.println("Smallest Number is: "+a[0]);
        System.out.println("Second Largest Number in an Array is: "+a[size-2]);

    }
}
