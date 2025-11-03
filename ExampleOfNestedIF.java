import java.util.*;
public class ExampleOfNestedIF {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int age;
        System.out.println("Enter you age:");
        age=sc.nextInt();
        boolean isValidLicense;
        System.out.println("If you have a license enter true; otherwise enter false");
        isValidLicense= sc.nextBoolean();
        if(age>=18) {
            if (isValidLicense) {
                System.out.println("You can Drive");
            } else {
                System.out.println("You can't Drive. your driving license is not valid. First, you have to get the Driving License ");
            }
        }
        else
            {
                System.out.println("Your too young to Drive, You want to drive you have to wait until you are 18");
            }

        }
    }

