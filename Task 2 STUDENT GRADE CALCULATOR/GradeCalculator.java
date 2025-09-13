import java.util.*;
class GradeCalculator
{
    public static void main(String[] args)
    {   
        
        System.out.println("Enter marks of Hindi : ");
          Scanner sc = new Scanner(System.in);
           int a = sc.nextInt();

        System.out.println("Enter marks of English :");
         
           int b = sc.nextInt();

        System.out.println("Enter marks of Maths :");
         
           int c = sc.nextInt();

        System.out.println("Enter marks of Science :");
        
           int d = sc.nextInt();

        System.out.println("Enter marks of SSt :");
         
           int e = sc.nextInt();

          int sum = a+b+c+d+e;
          System.out.println("\nTotal Marks:" + sum);

          float avg = sum/5f;
          System.out.println("\nAverage Percentage: " + avg +"%" );  

          if(avg>=81)
          {
            System.out.println("\nGrade: A");
          }
          else if(avg>=61)
          {
            System.out.println("Grade: B");
          }
          else if (avg>41)
          {
            System.out.println("Grade: C");
          }

         else if(avg>33)
        {
         System.out.println("Grade: D");
        }
        
           else
          {
            System.out.println("Fail");
          }
        
        

    }
}