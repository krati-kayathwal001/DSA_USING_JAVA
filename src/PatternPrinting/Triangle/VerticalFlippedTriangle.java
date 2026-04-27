package PatternPrinting.Triangle;

import java.util.Scanner;

public class VerticalFlippedTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1; i <= n; i++){
           for(int j = 1; j <= n-i; j++){
               System.out.print("  ");
           }
           for(int j = 1; j <= i; j++){
               System.out.print("* ");
           }
            System.out.println();
        }

        System.out.println("________________");
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n-i; j++){
                System.out.print("  ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }

        System.out.println("_____________");
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if((i+j) > n){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println("_____________");
        for(int i = 1; i <= n; i++){

            // print dashes
            for(int j = 1; j < i; j++){
                System.out.print("  ");
            }

            // print stars
            for(int j = 1; j <= n - i + 1; j++){
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
