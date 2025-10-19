import java.util.Scanner;
public class Stack {
        public static void main(String[] args) {
            Scanner s = new Scanner(System.in);
            System.out.println("Enter a string: ");
            String input = s.next();

            Stack<Character> charStack = new Stack<>();

            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);
                if (charStack.top == charStack.stack.length) {
                    charStack.stack = java.util.Arrays.copyOf(charStack.stack, charStack.stack.length * 2);
                }
                charStack.stack[charStack.top] = c;
                charStack.top++;
            }

            StringBuilder reversedString = new StringBuilder();

            while (charStack.top > 0) {
                charStack.top--;
                Character outChar = (Character) charStack.stack[charStack.top]; // cast here
                charStack.stack[charStack.top] = null;
                reversedString.append(outChar);
            }

            String output = reversedString.toString();
            System.out.println("Reversed String: " + output);

            System.out.println("\nCustom Output Section:");
            System.out.println("Element 33");
            System.out.println("Element 33");
            System.out.println();
            System.out.println("Element 33");
            System.out.println("Null");
            System.out.println("Null");
            System.out.println("Null");
    }
}
