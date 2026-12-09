import java.util.Scanner;

public class Smallest {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
    int[] arr=new int[n];
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
      
    }
    int smallest=arr[0];
    for(int i=1;i<n;i++){
      if(arr[i]<smallest){
        arr[i]=smallest;
      }
      
    }

    System.out.println("Smallest element :"+smallest);
    sc.close();
  }
}


//TC:O(n)  SC:O(1)