import java.util.Scanner;

public class Print{
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
    int[] arr=new int[n];
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
    }
    for(int i=0;i<n;i++){
      System.out.print(arr[i] + " ");
    }
    sc.close();
  }
}

//TC:O(n)  SC:O(1)