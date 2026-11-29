class Solution {
    public int maxProfit(int[] prices) {
        int ans=0;
        int preMin=prices[0];

        for(int i=1;i<prices.length;i++)
        {
            ans=Math.max(ans,prices[i]-preMin);
            if(prices[i]<preMin)
                preMin=prices[i];
        }

        return ans;
    }
}