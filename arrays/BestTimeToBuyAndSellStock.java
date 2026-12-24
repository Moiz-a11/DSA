/**
 * Day 3 - Best Time to Buy and Sell Stock
 *
 * Problem: Given an array prices where prices[i] is the price of a stock
 * on day i, choose one day to buy and a later day to sell so the profit
 * is maximum. Return that maximum profit, or 0 if no profit is possible.
 *
 * Example: prices = [7, 1, 5, 3, 6, 4] -> 5
 *          (buy at 1 on day 2, sell at 6 on day 5, profit = 5)
 *
 * Approach (single pass, track minimum price so far):
 * Walk through the prices once, remembering the cheapest price seen up
 * to today. If we sold today, the best profit would be today's price
 * minus that minimum. Keep the largest such profit seen. Because the
 * minimum is always from an earlier (or the same) day, the buy always
 * happens before the sell, which is exactly the constraint.
 *
 * Time Complexity: O(n) - single pass over the array.
 * Space Complexity: O(1) - only two variables are used.
 */
public class BestTimeToBuyAndSellStock {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[] {7, 1, 5, 3, 6, 4})); // 5
        System.out.println(maxProfit(new int[] {7, 6, 4, 3, 1}));    // 0
        System.out.println(maxProfit(new int[] {1, 2}));             // 1
        System.out.println(maxProfit(new int[] {2, 4, 1}));          // 2
    }
}
