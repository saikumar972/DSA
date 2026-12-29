package Stack;

import java.util.Stack;

public class NextLargestElement {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 4, 6, 1 };
        int[] result = new int[arr.length];
        result = findNextLargest(arr);
        for (int k : result) {
            System.out.println(k + " ");
        }
    }

    public static int[] findNextLargest(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> stack = new Stack<>();
        stack.push(arr[arr.length - 1]);
        result[arr.length - 1] = -1;
        for (int i = arr.length - 2; i >= 0; i--) {
            while (!stack.isEmpty() && arr[i] >= stack.peek()) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = stack.peek();
            }
            stack.push(arr[i]);
        }
        return result;
    }
}
