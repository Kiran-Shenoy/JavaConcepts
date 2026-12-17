package interfaces;
import java.util.*;
public class AdjacentCharcters {

	public String removeDuplicates(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {
            if (!stack.isEmpty() && stack.peek() == ch) {
                stack.pop();
            } else {
                stack.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder(stack.size());
        while (!stack.isEmpty()) {
            sb.append(stack.removeLast()); // Read from bottom to top of stack
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLine()) {
        	AdjacentCharcters sol = new AdjacentCharcters();
            String st = scanner.nextLine();
            System.out.println(sol.removeDuplicates(st));
        }
        scanner.close();
    }

}
