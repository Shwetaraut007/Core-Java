import java.util.*;

class PrimeCheck 
{
    public static void main(String[] args)
        {
             Scanner sc = new Scanner(System.in);
             System.out.print("Enter a number: ");
             int num = sc.nextInt();

             boolean prime = (num > 1);  
             for(int i = 2; i <= num/2 && prime; i++) 
               {
                   if(num % i == 0) prime = false;
               }

             System.out.println(num + (prime ? " is a Prime Number" : " is NOT a Prime Number"));
       }
}