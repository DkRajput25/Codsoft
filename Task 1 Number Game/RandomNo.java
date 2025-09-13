import java.util.*;
class RandomNo
{
    public static void main (String [] args)
    {
        RandomNo p = new RandomNo();
        p.check();
    }
          void check()
        {
             Scanner sc = new Scanner(System.in);
        Random r = new Random();
       
        int i = r.nextInt(101);
         
       int  count = 0;
        
        while(true)
         {    count = count + 1;
            System.out.println("Enter a number between (0-100): ");
        
        int a = sc.nextInt();
        if(a<i)
         {
            System.out.println("No. is Low");
           
        }
         else if(a>i)
        {
            System.out.println("No. is High");
        }
        else
        {
            System.out.println("No. is Correct");
            break;
        }
        if(count>=5)
        { 
             System.out.println("Max Limit for guessing is reached.\n\n");
           
            break;
         }  
         
          
    
         }
         System.out.println("\nDo you want to play again ? ");
           String x = sc.next();
            if(x.equalsIgnoreCase("yes"))
            {
                check();
            }
            else
            {
                System.out.println("Thankyou for playing");
                
            }
        }
  }  