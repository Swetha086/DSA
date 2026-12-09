import java.util.Scanner;

public class Average {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
    int sum=0;
    int[] arr=new int[n];
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
      sum+=arr[i];
    }
    System.out.println("Sum :"+sum);
    
    System.out.println("Average : "+(sum/n));
    sc.close();
  }
}

//TC:O(n)  SC:O(1)