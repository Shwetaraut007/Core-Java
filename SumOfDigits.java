class SumOfDigits
 {
    public static void main(String[] args) 
         {
             int num = 0;
             int sum = 0; 
            System.out.println("enter number.");
           
           
            while (num > 0) 
              {
                  int digit = num % 10;
                  sum = sum + digit;
                  num = num / 10;
              } 
           System.out.println("Sum of digits = " + sum);
    }
}
