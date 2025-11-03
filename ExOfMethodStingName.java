//Write a method greetUser(String name) that prints “Hello, [name]! Welcome to Java.”
public class ExOfMethodStingName {
    public static String greetUser(String name)
    {
        return name;
    }
    public static void main(String[] args)
    {
        String message= greetUser("Shilpa");
        System.out.println("Hello, "+message+"! Welcome to Java.");
    }
}

//public static String greetUser(String name)
//    {
//        return "Hello, "+message+"! Welcome to Java.";
//    }
// public static void main(String[] args)
//    {
//        String message=greetUser("Shilpa");
//        System.out.println(message);
//
//    }