package Stack;

import java.util.Stack;

public class ReverPolish {
    public static void main(String[] args) {
        String[] tokens = { "1", "2", "+", "3", "*", "4", "-" };
        System.out.println(evalRPN(tokens));
    }

    public static int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        for (String s : tokens) {
            if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
                int k1 = stack.pop();
                int k2 = stack.pop();
                if (s.equals("+")) {
                    result = k1 + k2;
                } else if (s.equals("-")) {
                    result = k2 - k1;
                } else if (s.equals("*")) {
                    result = k1 * k2;
                } else if (s.equals("/")) {
                    result = k2 / k1;
                }
                stack.push(result);
            } else {
                stack.push(Integer.parseInt(s));
            }
        }
        return result;
    }

}
