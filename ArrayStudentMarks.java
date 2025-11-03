public class ArrayStudentMarks {
    static int calculateTotal(int marks[])
    {
        int total=0;
        for(int m:marks)
        {
            total+=m;
        }
        return total;
    }
    public static void main(String[] args)
    {
        int marks[]={98,96,67,84,69,78};
        int totalMarks=calculateTotal(marks);
        System.out.println("Total Marks: "+totalMarks);
    }
}
