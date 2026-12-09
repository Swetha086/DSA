import java.util.Scanner;


  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of the array: ");
    int n=sc.nextInt();
    
    int count=0;
    int[] arr=new int[n];
    System.out.println("Enter Array elememts : ");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
      
  }
  System.out.println("Enter number : ");
  int num=sc.nextInt();
  for(int i=0;i<n;i++){
    if(arr[i]==num){
      count++;
    }
  }
  sc.close();
  System.out.println("Number of Occurences of "+num+" is "+count);
}
    

