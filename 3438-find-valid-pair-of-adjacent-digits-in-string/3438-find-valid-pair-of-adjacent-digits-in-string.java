class Solution {
    public String findValidPair(String s) {
        int[] freq = new int[10];
        for( int  i =0;i<s.length();i++){
            int digit = s.charAt(i) - '0';
            freq[digit]++;
        }
        for(int i = 0;i<s.length()-1;i++){
            int first = s.charAt(i) - '0';
            int sec = s.charAt(i+1) - '0';
            if(first != sec && freq[first]==first && freq[sec]==sec){
                return s.substring(i,i+2);
            }

        }
        return "";
    }
}