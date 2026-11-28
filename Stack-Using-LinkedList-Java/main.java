
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Stack {
    Node top;
    int count;

    Stack() {
        top = null;
        count = 0;
    }

    // Push operation
    void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        count++;
        System.out.println(data + " inserted");
    }

    // Pop operation
    void pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return;
        }

        System.out.println(top.data + " removed");
        top = top.next;
        count--;
    }

    // Peek operation
    void peek() {
        if (top == null) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Top element: " + top.data);
        }
    }

    // Check empty
    boolean isEmpty() {
        return top == null;
    }

    // Find size
    int size() {
        return count;
    }

    // Display stack
    void display() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }

        Node temp = top;

        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }
}

public class main {
    public static void main(String[] args) {

        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);

        System.out.print("Stack: ");
        s.display();

        s.peek();

        s.pop();

        System.out.print("After pop: ");
        s.display();

        System.out.println("Size: " + s.size());
        System.out.println("Is Empty: " + s.isEmpty());

        s.pop();
        s.pop();

        System.out.println("Is Empty: " + s.isEmpty());

        s.pop();
    }
}
