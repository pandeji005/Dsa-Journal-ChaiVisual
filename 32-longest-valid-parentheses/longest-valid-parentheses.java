class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> st = new Stack<>();
        int best=0;
        st.push(-1);
        char[] ch = s.toCharArray();
        for(int i=0;i<ch.length;i++){
            if(ch[i]=='(') st.push(i);
            else{
                st.pop();
                if(st.isEmpty()) st.push(i);
                else{
                    best = Math.max(best,i-st.peek());
                }
            }
        }
        return best;
    }
}