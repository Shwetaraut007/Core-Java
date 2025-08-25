import java.util.Scanner;

class SumFirstLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

       
        int last = num % 10;

       
        int first = num;
        while (first >= 10) {
            first = first / 10;
        }

        
        int sum = first + last;

       
        System.out.println("Number: " + num);
        System.out.println("First Digit: " + first);
        System.out.println("Last Digit: " + last);
        System.out.println("Sum of First and Last Digit: " + sum);
    }
}