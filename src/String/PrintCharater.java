package String;

public class PrintCharater {
    public static void printCharacter(String s){
        int len = s.length();
        for(int i = 0; i < len; i++){
            System.out.println(s.charAt(i));
        }
    }
}
