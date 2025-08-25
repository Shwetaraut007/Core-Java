import java.util.*;

class EmployeeNames 
{
    public static void main(String[] args) 
      {
          Scanner sc = new Scanner(System.in);

           System.out.print("How many employees? ");
           int n = sc.nextInt();
           sc.nextLine();  

            String names[] = new String[n];

        
             for(int i = 0; i < n; i++) 
                 {
                     System.out.print("Enter name of employee " + (i+1) + ": ");
                     names[i] = sc.nextLine();
                 }

              System.out.println("\nEmployee names in reverse order:");
              for(int i = n-1; i >= 0; i--) 
               {
                   System.out.println(names[i]);
                } 
        }
}