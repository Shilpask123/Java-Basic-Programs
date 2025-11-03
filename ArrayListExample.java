import java.util.ArrayList;
public class ArrayListExample {
    public static void main(String args[])
    {
        ArrayList<Integer> number=new ArrayList<>();
        number.add(1);
        number.add(8);
        number.add(6);
        number.add(3);
        number.remove(1);
        for(int n:number)
        {
            System.out.println(n);
        }
    }
}
