package String;

import java.util.Scanner;

import static String.PrintCharater.printCharacter;
import static String.StringLength.getLength;


public class StringMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String:");
        String s = sc.next();
        System.out.println("CHARACTER ARE:");
        printCharacter(s);
        int len = getLength(s);
        System.out.println("LENGTH OF STRING IS: "+len);
    }
}
