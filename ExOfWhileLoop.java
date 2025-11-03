public class ExOfWhileLoop {
    public static void main(String args[])
    {
        int i=2;
        int count=20;
        System.out.println("Even Number from 2 to 20:");
        while(i<=count)
        {
            if(i%2==0)
            {
                System.out.println(i);
            }
            i++;
        }
    }
}


//or
//int i = 2;
//while (i <= 20) {
//    System.out.println(i);
//    i += 2; or i=i+2;
//}
