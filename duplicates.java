import java.util.Scanner;

public class duplicates {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }

        // Step 1: Compare duplicates in arr and store them in arr2
        // Maximum possible duplicate pairs in an array of size n is n * (n - 1) / 2
        int s2 = 0;
        int[] arr2 = new int[n * (n - 1) / 2];

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    arr2[s2] = arr[i];
                    s2++;
                }
            }
        }

        // Step 2: Print only the unique elements from arr2
        System.out.println("Unique duplicate elements from arr2:");
        for (int i = 0; i < s2; i++) {
            boolean alreadyPrinted = false;

            // Check if arr2[i] has already appeared earlier in arr2
            for (int j = 0; j < i; j++) {
                if (arr2[i] == arr2[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                System.out.print(arr2[i] + " ");
            }
        }

        scanner.close();
    }
}