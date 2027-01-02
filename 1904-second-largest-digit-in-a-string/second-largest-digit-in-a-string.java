class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        List<Integer> al=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            char ch = s.charAt(i);
            if(Character.isDigit(ch))
            {
                int a = ch-'0';
                al.add(a);
            }
        }   
        int max = Integer.MIN_VALUE;
        int second_max = Integer.MIN_VALUE;
        for(int i=0;i<al.size();i++)
        {
            if(al.get(i) > max)
            {
                second_max = max;
                max = al.get(i);
            } else if(al.get(i) > second_max && al.get(i) < max) 
            {
                second_max = al.get(i);
            }
        }

        return second_max == Integer.MIN_VALUE ? -1 : second_max;
    }
}