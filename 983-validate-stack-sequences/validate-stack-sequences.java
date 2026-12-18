class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {

        Stack<Integer> st=new Stack<>();
        int n = pushed.length;
        int m = popped.length;
        int i = 0, j = 0;

        
        while(i < n && j < m)
        {
            st.push(pushed[i]);

            while(!st.isEmpty() && popped[j] == st.peek())
            {
                st.pop();
                j++;
            }
            i++;

        }

        return st.isEmpty();


        /*
        pushed = [1, 2, 3, 4, 5]
                              i
        
        
        popped = [4, 5, 3, 2, 1]
                              j


        stack = []

        output: True


        1) i is incrementing and we are pushing in the stack
           first we will check this
        2) if (popped[j] == st.peek()) then pop() from stack and increment j
            else increment i and push in stack

        3) return True if st.isEmpty() == empty else False
        */
    }
}