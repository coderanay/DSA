class Solution {
    public int longestSquareStreak(int[] nums) {
        int n = nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        int max = -1;
        Arrays.sort(nums);

        for(int i=0;i<n;i++)
        {
            int square = (int)Math.sqrt(nums[i]);
            int s = (square * square);
            if(s == nums[i] && map.containsKey(square))
            {
                map.put(nums[i], map.get(square)+1);
            }
            else 
            {
                map.put(nums[i], 1);
            }
        }

        for(Map.Entry<Integer,Integer> e: map.entrySet())
        {
            max = Math.max(max, e.getValue()); 
        }


        return max == 1 ? -1 : max;
    }
}