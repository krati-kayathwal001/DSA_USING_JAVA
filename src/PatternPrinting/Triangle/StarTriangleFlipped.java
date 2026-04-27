package PatternPrinting.Triangle;

import java.util.Scanner;

public class StarTriangleFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1; i <= n; i++){
            for(int j = 1;   j <= n+1-i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("________________");
        for(int i = 1; i <= n; i++){
            for(int j = 1;   j <= n+1-i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        System.out.println("_____________");
        for(int i = 1; i <= n; i++){
            for(int j = 1;   j <= n+1-i; j++){
                System.out.print((char)(j+96)+" ");
            }
            System.out.println();
        }
        System.out.println("_____________");
        for(int i = 1; i <= n; i++){
            for(int j = 1;   j <= n+1-i; j++){
                System.out.print((char)(i+64)+" ");
            }
            System.out.println();
        }
    }
}
