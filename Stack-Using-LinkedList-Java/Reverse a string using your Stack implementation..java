class ReverseString {

    static String reverse(String str) {

        Stack s = new Stack();

        // Push all characters into Stack
        for (int i = 0; i < str.length(); i++) {
            s.push(str.charAt(i));
        }

        String rev = "";

        // Pop characters to reverse String
        while (!s.isEmpty()) {
            rev = rev + s.pop();
        }

        return rev;
    }

    public static void main(String[] args) {

        String str = "HELLO";

        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reverse(str));
    }
}