public class LargestNumOfArray {
    public static void main(String args[])
    {
        int a[]={5, 8, 2, 10, 3};
        int Large=a[0];
        for(int i=0;i<a.length;i++)
        {
                if(a[i]>Large)
                {
                    Large=a[i];
                }
            }
        System.out.println("Largest number is: "+Large);
        }
    }

