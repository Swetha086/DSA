import java.util.Scanner;

public class SecondSmallest {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
    int smallest=Integer.MAX_VALUE;
    int second=Integer.MAX_VALUE;
    int[] arr=new int[n];
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
      if(arr[i]<smallest){
        second=smallest;
        smallest=arr[i];
      }
      else if(arr[i] < second && arr[i] > smallest) {
    second = arr[i];
}
    }
    System.out.println("smallest element :"+smallest);
    System.out.println("Second: "+second);
    sc.close();
  }
}
