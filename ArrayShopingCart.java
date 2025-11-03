public class ArrayShopingCart {
    public static void main(String[] args)
    {
       double prices[]={99.50,55,43.04,59,39.50};
        double total=0;

        for(double price: prices )
        {
            total+=price;
        }
        System.out.println("Total bill: ₹"+total);
    }
}
