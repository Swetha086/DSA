import java.util.Scanner;

public class Largest {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
    int largest=0;
    int[] arr=new int[n];
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
      if(arr[i]>largest){
        largest=arr[i];
      }
    }
    System.out.println("Largest element :"+largest);
    sc.close();
  }
}
//TC:O(n)  SC:O(1)
