import java.util.ArrayList;
import java.util.Scanner;
public class ArrayListEx3 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<String> shoppingList=new ArrayList<>();
        System.out.println("How many items you want to add: ");
        int count=sc.nextInt();
        //sc.nextLine();

        for(int i=0;i<count;i++)
        {
            System.out.println("Enter item "+i+": ");
            String items=sc.nextLine();
            shoppingList.add(items);
        }
        System.out.println("Your shopping list:");
        for(String item:shoppingList)
        {
            System.out.println("- "+item);
        }
        System.out.println("Total items in list:"+shoppingList.size());
    }
}
