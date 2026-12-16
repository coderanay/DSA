class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int i = 0;
        int prevSubLen = 0;
        int result = 0;
        while(i < n)
        {
            int j = i;
            while(j+1<n && nums[j] <= nums[j+1])
            {
                j++;
            }

            int len = (j-i)+1;
            result = Math.max(result, len+1);

            // Explore Merging : prevSubArray + newSubArray
            // nums[i-1] = x
            boolean replaceLeft = false;
            boolean replaceCurr = false;
            if(i-2 >= 0 && i < n)
            {
                replaceLeft = nums[i-2] <= nums[i];
            }
            if(i-1 >= 0 && i+1 < n)
            {
                replaceCurr = nums[i-1] <= nums[i+1];
            }

            if(replaceLeft || replaceCurr)
            {
                result = Math.max(result, prevSubLen + len);
            }

            prevSubLen = len;
            i = j+1;
        }

        return Math.min(result,n);
    }
}