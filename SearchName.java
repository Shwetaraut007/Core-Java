import java.util.*;

class SearchName 
{
      public static void main(String[] args) 
          {
                    Scanner sc = new Scanner(System.in);

                    System.out.print("How many names? ");
                     int n = sc.nextInt();
                    sc.nextLine(); // buffer clear

                    String names[] = new String[n];

                    for(int i = 0; i < n; i++) 
                       {
                           System.out.print("Enter name " + (i+1) + ": ");
                           names[i] = sc.nextLine();
                      }

                    System.out.print("\nEnter name to search: ");
                    String search = sc.nextLine();

                     int index = -1;
                     for(int i = 0; i < n; i++)
                       {
                             if(names[i].equalsIgnoreCase(search))
                             {
                                    index = i;
                                    break;
                              }
                        }

                     if(index != -1)
                          System.out.println(search + " found at index " + index);
                    else
                          System.out.println(search + " not found in the array.");
              }
}