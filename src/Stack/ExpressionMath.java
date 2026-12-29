package Stack;

import java.util.Stack;

public class ExpressionMath {
    public static void main(String[] args) {
        String k = "18+(7+(2-4))";
        int total = function(k);
        System.out.println(total);
    }

    public static int function(String k) {
        int result = 0;
        int currentValue = 0;
        int sign = 1;
        Stack<Integer> stack = new Stack<>();
        for (char c : k.toCharArray()) {
            if (Character.isDigit(c)) {
                currentValue = currentValue * 10 + c - '0';
            } else if (c == '+' || c == '-') {
                result += sign * currentValue;
                sign = (c == '+') ? 1 : -1;
                currentValue = 0;
            } else if (c == '(') {
                stack.add(result);
                stack.add(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result += sign * currentValue;
                currentValue = 0;
                result = result * stack.pop();
                result = result + stack.pop();
            }
        }
        return result + sign * currentValue;
    }
}
