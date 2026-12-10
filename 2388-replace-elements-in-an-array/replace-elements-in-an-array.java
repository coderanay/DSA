class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int m = operations.length;
        Map<Integer,Integer> map=new HashMap<>();
        int n = nums.length;
        for(int i=0;i<n;i++)
        {
            map.put(nums[i], i);
        }

        for(int j=0;j<m;j++)
        {
            int a = operations[j][0];
            int b = operations[j][1];
            if(map.containsKey(a))
            {
                int value = map.get(a);
                map.put(b,value);
                map.remove(a, value);
            }   
        }

        for(Map.Entry<Integer,Integer> e: map.entrySet())
        {
            int value = e.getKey();
            int index = e.getValue();
            nums[index] = value;
        }


        return nums;

    }
}

 /*

    6, 1
    {
        1, 0
        2, 1
        4, 2
        1, 3
    }

    

    operations = [[1,3],[4,7],[6,1]]


 */

