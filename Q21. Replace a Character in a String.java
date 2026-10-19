
import java.util.*;

public class Main {

    static String replaceChar(String s, char oldChar, char newChar, int i) {
        if (i == s.length()) {
            return "";
        }

        char current = s.charAt(i);

        if (current == oldChar) {
            current = newChar;
        }

        return current + replaceChar(s, oldChar, newChar, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char oldChar = sc.nextLine().charAt(0);
        char newChar = sc.nextLine().charAt(0);

        System.out.println(replaceChar(s, oldChar, newChar, 0));
    }
}
