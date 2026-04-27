package Array_1D;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.println("Enter elements:");
        for(int  i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }

        int start = 0;
        int end = arr.length-1;

        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println("REVERSE ARRAY IS:");
        for (int val : arr){
            System.out.println(val);
        }
    }
}
