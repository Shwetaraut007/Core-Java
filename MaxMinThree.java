import java.util.scanner;
class MaxMinThree {
    public static void main(String[] args) {
        // तीन integer values Command Line Argument ने घेणे
        int a = 0;
        int b = 1;
        int c = 2;

        // Maximum शोधणे
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        // Minimum शोधणे
        int min = a;
        if (b < min) {
            min = b;
        }
        if (c < min) {
            min = c;
        }

        System.out.println("Numbers are: " + a + ", " + b + ", " + c);
        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }
}