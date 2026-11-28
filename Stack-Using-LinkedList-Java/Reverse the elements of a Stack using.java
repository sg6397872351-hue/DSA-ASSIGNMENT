
import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();

        // Push elements into first stack
        stack1.push(10);
        stack1.push(20);
        stack1.push(30);
        stack1.push(40);
        stack1.push(50);

        System.out.println("Original Stack: " + stack1);

        // Transfer elements to second stack
        while (!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }

        System.out.println("Reversed Stack: " + stack2);
    }
}
