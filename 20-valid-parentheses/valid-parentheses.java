class Solution {
    public boolean isValid(String s) {
        Stack<Character> res = new Stack<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c=='(' || c=='{' || c=='[') res.push(c);
            else{
                if(res.isEmpty()) return false;
                char top = res.pop();
                if(c==')' && top!='(') return false;
                if(c==']' && top!='[') return false;
                if(c=='}' && top!='{') return false;

            }
        }
        return res.isEmpty();
    }
}