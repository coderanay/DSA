class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        st.push(s.charAt(0));
        for(int i=1;i<n;i++)
        {
            char c = s.charAt(i);
            if(!st.isEmpty() &&( Math.abs(c - st.peek()) == 1 || Math.abs(c - st.peek()) == 25))
            {
               st.pop();
            } else 
            {
                st.push(c);
            }
        }

        while(!st.isEmpty())
        {
            
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}