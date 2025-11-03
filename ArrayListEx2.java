import java.util.ArrayList;
public class ArrayListEx2 {
    public static void main(String[] args)
    {
        ArrayList<String> shoppingList=new ArrayList<>();
        shoppingList.add("Milk");
        shoppingList.add("Bread");
        shoppingList.add("Eggs");
        shoppingList.add("Rice");

        System.out.println("Initial Shopping List: "+shoppingList);

        shoppingList.remove(1); //remove the element at index 1 ("Bread")

        shoppingList.add("Fruits");
        System.out.println("After Removing Bread and Adding Fruits:"+shoppingList);
        System.out.println("Total items in list: "+shoppingList.size());

    }
}
