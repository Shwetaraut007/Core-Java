import java.util.Scanner;

class PalindromeCheck 
{
    public static void main(String[] args) 
      {
           Scanner sc = new Scanner(System.in);

           System.out.print("Enter a String: ");
           String str = sc.nextLine();

          String rev = new StringBuilder(str).reverse().toString();

           if(str.equalsIgnoreCase(rev)) 
              {
                   System.out.println(str + " is a Palindrome String.");
               } 
           else  
              {
                System.out.println(str + " is NOT a Palindrome String.");
              }
      } 
}