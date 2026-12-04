class Solution {
    public int firstMatchingIndex(String s) {
        if(s.length()==1) return 0;
        int left = 0;
        int right = s.length()-1;
        char[] ch = s.toCharArray();
        for(int i=0;i<ch.length-1;i++){
            if(ch[left]==ch[right]) return left;
            left++;
            right--;
        }
        return -1;
    }
}