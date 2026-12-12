class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int num1 = -1;
        int num2 = -1;
        long e = 100000;
        for(int i=0;i<n;i++)
        {
            int num = Math.abs(nums[i]);
            if(num > num1)
            {
                num2 = num1;
                num1 = num;
            } else if(num > num2)
            {
                num2 = num;
            }
        }

        return (long)num1 * num2 * e;
    }
}