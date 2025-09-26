import java.util.ArrayList;
import java.util.Scanner;

public class MoveEndToZero {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
         System.out.println("Enter array size");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        moveEndToZero(arr);
        printArray(arr);
        
    }
    public static void moveEndToZero(int[] nums) {
        ArrayList<Integer> list1 = new ArrayList<>();
       ArrayList<Integer> list2 = new ArrayList<>();
       for(int val : nums){
        if(val == 0){
            list1.add(0);
        }
        else{
            list2.add(val);
        }
       }

       int idx = 0;
       for(int i = 0; i < list2.size(); i++){
        nums[idx++] = list2.get(i);
       }
       for(int i = 0; i < list1.size(); i++){
        nums[idx++] = list1.get(i);
       }
       
    }
    public static void printArray(int[] arr){
        for(int val : arr){
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
