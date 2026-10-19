
import java.util.*;

public class Main {

    static int findMax(int[] arr, int i) {
        if (i == arr.length - 1) {
            return arr[i];
        }

        int max = findMax(arr, i + 1);

        if (arr[i] > max) {
            return arr[i];
        }

        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(findMax(arr, 0));
    }
}
