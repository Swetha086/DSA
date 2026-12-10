public class Prefixsum {
  public static void main(String[] args) {
    int[] arr={2,4,6,8,10};
    int[] arr1=new int[arr.length];
    arr1[0]=arr[0];
    for(int i=1;i<arr.length;i++){
      arr1[i]=arr1[i-1]+arr[i];
    }
    System.out.println("Prefix Sum");
    for(int i=0;i<arr1.length;i++){
      System.out.println(arr1[i] + " ");
    }
  }
}
