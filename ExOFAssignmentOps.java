public class ExOFAssignmentOps {
    public static void main(String args[])
    {
        int salary=50000;
        int bonus=5000;
        int Tax=10000;
        System.out.println("Your Salary:"+ salary);
        System.out.println("Credited 5000 Rupees as Bonus: "+ (salary+=bonus));
        System.out.println("Deducted 10000 Rupees as Taxes:"+ (salary-=Tax));
        System.out.println("Two Months Salary:"+ (salary*=2));
        System.out.println("Split among 3 people:"+ (salary/=3));
        System.out.println("Remender of Divided by 7:"+ (salary%=7));

    }
}
