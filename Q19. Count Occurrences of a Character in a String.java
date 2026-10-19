
import java.util.*;

public class Main {

    static int countChar(String s, char ch, int i) {
        if (i == s.length()) {
            return 0;
        }

        int count = (s.charAt(i) == ch) ? 1 : 0;

        return count + countChar(s, ch, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char ch = sc.nextLine().charAt(0);

        System.out.println(countChar(s, ch, 0));
    }
}
