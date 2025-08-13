package sprint;
import java.util.Stack;

public class ParenthesesBalanceChecker {
    public boolean isBalanced(String str) {
        if (str == null) {
            return false;
        }

        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty()) {
                    return false; 
                }
                stack.pop();
            }
        }

        return stack.isEmpty();
    }
}
