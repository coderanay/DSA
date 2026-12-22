class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        Map<Character, Integer> map=new HashMap<>();
        List<Integer> al=new ArrayList<>();
        int sum = 0;
        for(int i=0;i<n;i++)
        {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        for(Map.Entry<Character,Integer> e: map.entrySet())
        {
            al.add(e.getValue());
        }

        Collections.sort(al);
        
        int d = map.size() - k;

        if(d <= 0) return 0;

        System.out.println(d);

        for(int i=0;i<d;i++)
        {
            // System.out.println(al.get(i));
            sum += al.get(i);
        }


        return sum;


    }
}

