package Best_Time_To_Buy_And_Sell_Stock;

public class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i=0; i<prices.length; i++){
            minPrice = Math.min(prices[i], minPrice);

            int profit = prices[i] - minPrice;

            maxProfit = Math.max(profit, maxProfit);
        }

        return maxProfit;
    }
}