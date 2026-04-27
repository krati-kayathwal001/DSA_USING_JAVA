package String;

public class StringLength {
    public static int getLength(String s){
        int len = s.length();
        int count = 0;
        for(int i = 0; i < len; i++){
            count++;
        }
        return count;
    }
}
