package encapsulation;
import java.util.*;
public class LoopPalin {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
        String str = scan.next();
        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        if (str.equalsIgnoreCase(rev)) {
            System.out.println(str + " is a palindrome.");
        } else {
            System.out.println(str + " is not a palindrome.");
        }
    }

}
