class Solution {
    public int maxProfit(int[] prices) 
    {
        if(prices == null || prices.length == 0)
        {
            return 0;
        }
 
        int lowestPrice = prices[0];
        int maxProfit = 0;

        for(int i = 0; i < prices.length; i++)
        {
            int currentProfit = prices[i] - lowestPrice;

            if(currentProfit > maxProfit)
            {
                maxProfit = currentProfit;
            }

            if(prices[i] < lowestPrice)
            {
                lowestPrice = prices[i];
            }
        }
        return maxProfit;
        
    }
    public static void main(String[] args)
    {
        Solution obj = new Solution();
        int[] prices = {7,1,5,3,6,4};
        int profit = obj.maxProfit(prices);
        System.out.println(profit);
    }
}
