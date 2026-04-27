package Array_1D;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.println("Enter elements:");
        for(int  i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int target = 67;
        boolean flag = false;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                System.out.println("Target "+ target+" found at index :"+ i);
                flag = true;
            }
        }
        if(flag){
            System.out.println("FOUND");
        }else{
            System.out.println("NOT FOUND");
        }

    }
}
