import java.util.Scanner;

public class sumQuery {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int [] arr={2,4,6,8,10};
    int r=sc.nextInt();
    int l=sc.nextInt();
    int sum=0;
    for(int i=l;i<=r;i++){
      sum+=arr[i];

    }
    System.out.println(sum);
  }
}
