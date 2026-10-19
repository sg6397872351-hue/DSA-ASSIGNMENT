
import java.util.*;

public class Main {

    static void reverse(String s) {
        if (s.length() == 0) {
            return;
        }

        reverse(s.substring(1));
        System.out.print(s.charAt(0));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        reverse(s);
    }
}
