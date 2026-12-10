public class Suffixsum {
  public static void main(String[] args) {
    int[] arr={2,4,6,8,10};
    int len=arr.length;
    int[] arr1=new int[len];
    arr1[len-1]=arr[len-1];
    for(int i=len-2;i>=0;i--){
      arr1[i]=arr1[i+1]+arr[i];
    }
    System.out.println("Prefix Sum");
    for(int i=0;i<arr1.length;i++){
      System.out.println(arr1[i] + " ");
    }
  }
}
