import java.util.*;

class ReverseWords
 {
       public static void main(String[] args)
           {
               Scanner sc = new Scanner(System.in);
        
               System.out.print("Enter number of words: ");
               int n = sc.nextInt();
               sc.nextLine();  // consume newline

               String words[] = new String[n];
        
               System.out.println("Enter " + n + " words:");
               for(int i = 0; i < n; i++)
                 {
                     words[i] = sc.nextLine();
                 }

              System.out.println("\nWords in reverse order:");
              for(int i = 0; i < n; i++) 
                 {
                     String word = words[i];
                     String rev = "";

                     for(int j = word.length()-1; j >= 0; j--)
                       {
                           rev = rev + word.charAt(j);
                        }
                        System.out.println(rev);
                   }
        }
}