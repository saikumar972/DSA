package Stack;

import java.util.Map;
import java.util.Stack;

public class ValidExpression {
    public static void main(String[] args) {
        String k = "{([])}";
        boolean isValid = isValidExpression(k);
        System.out.println(isValid);
    }

    public static boolean isValidExpression(String k) {
        Map<Character,Character> map = Map.of('(',')','{','}','[',']');
        Stack<Character> charStack = new Stack<>();
        for(Character c: k.toCharArray()) {
            if(map.containsKey(c)){
                charStack.push(c);
            }
            else if(!charStack.isEmpty() && c.equals(map.get(charStack.peek()))) {
                charStack.pop();
            }else {
                return false;
            }
        }
        return charStack.empty();
    }
}
