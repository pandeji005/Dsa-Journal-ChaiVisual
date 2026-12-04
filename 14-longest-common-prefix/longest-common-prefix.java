class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder s = new StringBuilder();
        Arrays.sort(strs);
        char[] left = strs[0].toCharArray();
        char[] right = strs[strs.length-1].toCharArray();
        for(int i=0;i<left.length;i++){
            if(left[i]!=right[i]) break;
            s.append(left[i]);
        }

        return s.toString();
    }
}