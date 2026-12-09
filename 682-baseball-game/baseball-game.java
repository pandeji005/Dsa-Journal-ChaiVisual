class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int res=0;
        for(String s : operations){
            if(s.equals("+")){
                int top = st.pop();
                int ntop = top + st.peek();
                st.push(top);
                st.push(ntop);
            }else if(s.equals("D")){
                st.push(2*st.peek());
            }else if(s.equals("C")){
                res-=st.pop();
                continue;
            }else{
                st.push(Integer.valueOf(s));
            }
            res+=st.peek();
        }
        return res;
    }
}