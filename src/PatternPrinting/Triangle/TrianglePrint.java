package PatternPrinting.Triangle;

import java.util.Scanner;

public class TrianglePrint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("_______________");
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }

        System.out.println("______________");
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
        System.out.println("__________");
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }

        System.out.println("__________");
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print((char)(i+64)+" ");
            }
            System.out.println();
        }
        System.out.println("__________");
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                if(i%2 == 0){
                    System.out.print((char)(j+64)+" ");
                }else{
                    System.out.print(j+" ");
                }
            }
            System.out.println();
        }

    }
}
