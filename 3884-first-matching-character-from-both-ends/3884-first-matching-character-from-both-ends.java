class Solution {
    public int firstMatchingIndex(String s) {
        for(int i = 0;i<=s.length()/2;i++){
            int right = s.length() - 1-i;
            if(s.charAt(i) == s.charAt(right)){
                return i;
            }
        }
        return -1;
    }
}