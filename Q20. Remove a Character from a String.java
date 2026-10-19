
import java.util.*;

public class Main {

    static String removeChar(String s, char ch, int i) {
        if (i == s.length()) {
            return "";
        }

        if (s.charAt(i) == ch) {
            return removeChar(s, ch, i + 1);
        }

        return s.charAt(i) + removeChar(s, ch, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char ch = sc.nextLine().charAt(0);

        System.out.println(removeChar(s, ch, 0));
    }
}
