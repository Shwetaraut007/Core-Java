import java.util.*;

class CityNamesAscending1
{
     public static void main(String[] args)
        {
              Scanner sc = new Scanner(System.in);

              System.out.print("Enter number of cities: ");
              int n = sc.nextInt();
              sc.nextLine();  // buffer clear

              String cities[] = new String[n];
      
              for(int i = 0; i < n; i++)
               {
                   System.out.print("Enter city " + (i+1) + ": ");
                    cities[i] = sc.nextLine();
                }
      
              Arrays.sort(cities);
 
              System.out.println("\nCities in Ascending Order:");
              for(String city : cities) 
                 {
                     System.out.println(city);
                 }
         }
}   