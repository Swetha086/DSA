/*public class equi {
  public static void main(String[] args) {
    int[] arr={ 1,3,5,2,2};
    int len=arr.length;
    
    for(int i=1;i<len;i++){
      int pivot=i;
      int leftsum=0;
    int rightsum=0;
      for(int j=0;j<pivot;j++){
        leftsum+=arr[j];

      }
      for(int k=pivot+1;k<len;k++){
        rightsum+=arr[k];
      }
      if(leftsum==rightsum){
      System.out.println(pivot);
    }

    }
   
  }
}
  */
public class equi {
  public static void main(String[] args) {
    int[] arr={ 1,1,1,1,5,2,2};
    int len=arr.length;
    int pivot=-1;
    
    for(int k=1;k<len-2;k++){
      
     
  
        int leftsum=0;
        int rightsum=0;
        pivot=k;

      
      for(int i=0;i<len;i++){
        if(i<pivot){
        leftsum+=arr[i];
      }
      else if(i>pivot){
        rightsum+=arr[i];
      }

    }
    if(leftsum==rightsum){
      System.out.println("Index: "+pivot);
      break;
    }

    }
   
  }
}

