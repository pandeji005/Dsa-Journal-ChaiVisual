class Solution {
    public boolean isPalindrome(String s) {
        String s1 = s.toLowerCase();
        int l = 0;
        int r = s1.length()-1;
        while(l<r){
            if(!Character.isLetterOrDigit(s1.charAt(l))) l++;
            else if(!Character.isLetterOrDigit(s1.charAt(r))) r--;
            else if(s1.charAt(l)!=s1.charAt(r)) return false;
            else{
                l++;
                r--;
            }
        }
        return true;
    }
}