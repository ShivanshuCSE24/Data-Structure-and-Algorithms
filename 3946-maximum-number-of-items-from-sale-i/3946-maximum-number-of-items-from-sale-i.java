
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] dp = new int[budget + 1];

        int minPrice = Integer.MAX_VALUE;

        // Process every item type
        for (int i = 0; i < n; i++) {

            int factor = items[i][0];
            int price = items[i][1];

            minPrice = Math.min(minPrice, price);

            // Calculate purchased + free copies
            int value = 0;

            for (int j = 0; j < n; j++) {
                if (items[j][0] % factor == 0) {
                    value++;
                }
            }

            // 0/1 Knapsack
            for (int j = budget; j >= price; j--) {

                dp[j] = Math.max(
                    dp[j],
                    dp[j - price] + value
                );
            }
        }

        // Use remaining budget to buy cheapest items
        int ans = 0;

        for (int i = 0; i <= budget; i++) {

            int extraItems = (budget - i) / minPrice;

            ans = Math.max(ans, dp[i] + extraItems);
        }

        return ans;
    }
}
