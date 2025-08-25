import java.util.*;

class DisplayVowels 
  {
        public static void main(String[] args)
            {
                 Scanner sc = new Scanner(System.in);
                 System.out.print("Enter a string: ");
                 String str = sc.nextLine();

                 System.out.println("Vowels in the string are:");
                 for(int i = 0; i < str.length(); i++) 
                    {
                        char ch = Character.toLowerCase(str.charAt(i));
                        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
                            {
                                System.out.println(str.charAt(i));
                             }
                      }
              }
}