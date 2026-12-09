import java.util.Scanner;

public class Search {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
  
    int[] arr=new int[n];
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();   
    }
    System.out.println("Enter key value : ");
    int key=sc.nextInt();
    for(int i=0;i<n;i++){
      if(arr[i]==key){
        System.out.println("Key found");
        sc.close();
        return;
      }
    }
  System.out.println("Not found");
  sc.close();
  }
}

//TC:O(n) SC: O(1)
