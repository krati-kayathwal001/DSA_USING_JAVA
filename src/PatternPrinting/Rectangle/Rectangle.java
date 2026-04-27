package PatternPrinting.Rectangle;

import java.util.Scanner;

public class Rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int col = sc.nextInt();

        // row*col pattern
        for(int i = 1; i <= rows; i++){
            for(int j = 1; j <= col; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
