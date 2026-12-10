/*public class SQP {
  public static void main(String[] args) {
    int[] arr={2,4,6,8,10};
    int l=1;
    int r=3;
    int n=arr.length;
    int[] arr1=new int[r];
    arr1[0]=arr[l];
    for(int i=1;i<=r;i++){
      arr1[i]=arr1[i-1]+arr[i];
    }
    for(int i=0;i<n;i++){
      System.out.print(arr1[i]+ " ");
    }
  }  
}
*/
public class SQP {
  public static void main(String[] args) {
    int[] arr={2,4,6,8,10};
    
    int n=arr.length;
    int[] prefix=new int[n];
    prefix[0]=arr[0];
    for(int i=1;i<n;i++){
      prefix[i]=prefix[i-1]+arr[i];
    }
    int l=1;
    int r=3;

    int sum;
    if(l==0){
      sum=prefix[r];
    }
    else{
      sum=prefix[r]-prefix[l-1];
    }
    System.out.println(sum);
  }  
}