import java.util.*;
public class part1 {

    int binarysearch(int arr[],int x){
        int l = 0;
        int r = arr.length - 1;
        while(l <= r){
            int m = l + (r - 1) / 2;
            if(arr[m] == x){
                return m;
            }
            if(arr[m] < x){
                l = m + 1;
            }
            else{
                r = m - 1;
            }
        }
        return - 1;
    }
    public static void main(String[] args) {
      Scanner S = new Scanner(System.in);
      System.out.println("Enter the number of elements you need in the aray");
      int n = S.nextInt();
      int arr[] =new int[n];
      System.out.println("Enter the elemnt of the aray in acceding order");
      for(int i = 0; i < n; i++){
        arr[i] = S.nextInt();
      }
      System.out.println("Enter the elemt you want to surch in the aray");
      int x = S.nextInt();
      part1 object = new part1();
      int result = object.binarysearch(arr, x);
      if(result == -1){
        System.out.println("Elemnt not found in array");
      }
      else{
        System.out.println("Elemnt is present at index " + result);
      }
    }

}
