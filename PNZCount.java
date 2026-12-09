import java.util.Scanner;

public class PNZCount {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
    int[] arr=new int[n];
    int positive=0;
    int negative=0;
    int zero=0;
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
     if(arr[i]>0){
      positive++;
     } 
     else if(arr[i]<0){
      negative++;
     }
     else{
      zero++;
     }
    }

    System.out.println("Count of positive numbers :"+positive);
    System.out.println("Count of negative numbers :"+negative);
    System.out.println("Count of zeros :"+zero);
    sc.close();
  }
}
//TC: O(n)  SC: (1)