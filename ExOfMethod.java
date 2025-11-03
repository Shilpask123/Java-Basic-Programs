//Write a method square(int num) that returns the square of a number.
public class ExOfMethod {
    public static int square(int num)
    {
        return  num*num;
    }
    public static void main(String[] args){
        int num=4;
       int area =square(num);
       System.out.println("Area of Square:"+area);
    }
}
//System.out.println("Area of Square 5: " + square(5));
//System.out.println("Area of Square 6: " + square(6));