import java.util.Arrays;
import java.util.Scanner;

public class Copy {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
    int[] arr=new int[n];
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
    }
    System.out.println("Arry Elements: ");
    for(int i=0;i<n;i++){
      System.out.print(arr[i]+ " ");
    }
    int[] copy = Arrays.copyOf(arr, n);
    System.out.println("Copyied array: ");
    for(int i=0;i<n;i++){
      System.out.print(copy[i] + " ");
    }
    sc.close();
  }
}

//TC: O(n) SC:O(n)
