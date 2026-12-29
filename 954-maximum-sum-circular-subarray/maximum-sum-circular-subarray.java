class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxSum=nums[0];
        int curMaxSum=0;

        int minSum=nums[0];
        int curMinSum=0;

        int total=0;

        for(int i=0;i<nums.length;i++)
        {
            total+=nums[i];

            //kadanes Algo
            curMaxSum+=nums[i];
            maxSum=Math.max(maxSum,curMaxSum);
            if(curMaxSum<0)
            {
                curMaxSum=0;
            }

            //calculating minimum subarray sum
            curMinSum+=nums[i];
            minSum=Math.min(minSum,curMinSum);

            if(curMinSum>0)
            {
                curMinSum=0;
            }
        }

        if(maxSum<0)
         return maxSum;
        
        return Math.max(maxSum,total-minSum);
    }
}