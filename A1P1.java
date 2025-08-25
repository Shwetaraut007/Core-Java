import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        
        String cleanedStr = str.replaceAll("\\s+", "").toLowerCase();

       
        String reversed = new StringBuilder(cleanedStr).reverse().toString();

       
        if (cleanedStr.equals(reversed)) {
            System.out.println(str + " is a Palindrome.");
        } else {
            System.out.println(str + " is NOT a Palindrome.");
        }

        sc.close();
    }
}