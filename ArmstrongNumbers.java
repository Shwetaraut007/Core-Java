import java.util.*;

class ArmstrongNumbers 
   {
        public static void main(String[] args) 
           {
                     Scanner sc = new Scanner(System.in);

                       System.out.print("Enter how many numbers: ");
                        int n = sc.nextInt();

                       int input[] = new int[n];
                       ArrayList<Integer> armstrongList = new ArrayList<>();
   
                       for(int i = 0; i < n; i++)
                         {
                                 System.out.print("Enter number " + (i+1) + ": ");
                                 input[i] = sc.nextInt();
                                 if(isArmstrong(input[i])) 
                                   {
                                          armstrongList.add(input[i]);
                                   }
                           }

                         System.out.println("\nArmstrong numbers are:");
                         for(int num : armstrongList)
                          {
                               System.out.println(num);
                           }
               }

                            static boolean isArmstrong(int num)
                               {
                                    int sum = 0, temp = num;
                                   int digits = String.valueOf(num).length();
   
                                    while(temp > 0) 
                                        {
                                             int d = temp % 10;
                                             sum += Math.pow(d, digits);
                                             temp /= 10;
                                          }
                                      return sum == num;
                                 }
}