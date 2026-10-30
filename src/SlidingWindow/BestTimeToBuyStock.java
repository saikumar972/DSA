package SlidingWindow;

public class BestTimeToBuyStock {
    public static void main(String[] args) {
        int[] prices = {2,3,4,6,7,8,0,9};
        int profit = maxProfit(prices);
        System.out.println("max profit is "+profit);
    }
    private static int maxProfit(int[] prices) {
        int max = 0;
        int right = 1;
        int left = 0;
        while(right<prices.length) {
            int price = prices[right] - prices[left];
            max = Math.max(price, max);
            if(prices[left]>prices[right]) {
                left = right;
            }
            right++;
        }
        return max;
    }
}
