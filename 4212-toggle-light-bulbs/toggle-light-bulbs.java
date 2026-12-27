class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> al=new ArrayList<>();
        Map<Integer,Integer> map=new HashMap<>();
        for(int a: bulbs)
        {   
            map.put(a, map.getOrDefault(a,0)+1);
        }

        for(Map.Entry<Integer,Integer> e:map.entrySet())
        {

            if(e.getValue() % 2 == 1)
            {
                al.add(e.getKey());
            }
        }

        Collections.sort(al);

        return al;

    }
}