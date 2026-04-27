package Array_1D;

import java.util.Scanner;

public class SumOFArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int[] arr = new int[5];
        System.out.println("Enter elements:");
        for(int  i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        System.out.println("SUM IS: "+sum);
    }
}
