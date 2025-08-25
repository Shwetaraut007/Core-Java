import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

class UnionArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();
        int arr1[] = new int[n1];

        System.out.println("Enter elements of first array:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();
        int arr2[] = new int[n2];

        System.out.println("Enter elements of second array:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        // Diamond operator वापरायचं नसेल, तर हा syntax वापरा:
        Set<Integer> unionSet = new HashSet<Integer>();

        for (int i : arr1) {
            unionSet.add(i);
        }

        for (int i : arr2) {
            unionSet.add(i);
        }

        System.out.println("Union of two arrays:");
        for (int num : unionSet) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
