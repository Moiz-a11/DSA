// Day 7: Valid Parentheses
// Topic: Stack
//
// Problem: Given a string s containing only '(', ')', '{', '}', '[' and ']',
// return true if the brackets are valid: every opening bracket is closed by
// the same type of bracket, and brackets close in the correct order.
//
// Example: s = "()[]{}" -> true
//          s = "(]"     -> false
//          s = "([)]"   -> false
//
// Approach (stack of opening brackets):
// Walk through the string once. Push every opening bracket onto a stack.
// When a closing bracket arrives, it must match the most recent unmatched
// opening bracket, which is exactly the top of the stack. If the stack is
// empty or the top does not match, the string is invalid. At the end, the
// stack must be empty, meaning every opening bracket found its pair.
//
// Time Complexity: O(n) - single pass over the string.
// Space Complexity: O(n) - worst case all characters are opening brackets.
import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParentheses {
    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                if ((c == ')' && open != '(')
                        || (c == '}' && open != '{')
                        || (c == ']' && open != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()[]{}")); // true
        System.out.println(isValid("(]"));     // false
        System.out.println(isValid("([)]"));   // false
        System.out.println(isValid("{[]}"));   // true
    }
}
