package Array_1D;

import java.util.Scanner;

public class AccessingArray {
    public static void main(String[] args) {
        int[] arr;
        arr = new int[3];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array element of size 3");
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Array Elements are:");
        for(int val : arr){
            System.out.print(val+",");
        }


    }
}
