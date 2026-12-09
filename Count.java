import java.util.Scanner;

public class Count {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
    int even=0;
    int odd=0;
    int[] arr=new int[n];
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
      if(arr[i]%2==0){
        even++;
      }
      else{
        odd++;
      }
    }
    System.out.println("Number of even elements: "+even);
    System.out.println("Number of odd elements: "+odd);
    sc.close();
  }
}
//TC:O(n)  SC:O(1)