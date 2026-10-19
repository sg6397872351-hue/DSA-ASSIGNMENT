
import java.util.*;

public class Main {

    static int binaryToDecimal(String s, int i) {
        if (i == s.length()) {
            return 0;
        }

        int digit = s.charAt(i) - '0';

        return digit * (int) Math.pow(2, s.length() - 1 - i)
                + binaryToDecimal(s, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String binary = sc.nextLine();

        System.out.println(binaryToDecimal(binary, 0));
    }
}
