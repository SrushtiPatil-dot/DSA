class Solution {
    public String sortSentence(String s) {
        String[] words = s.split(" ");
        String[] res = new String[words.length];

        for(String word: words){
            int indx = word.charAt(word.length() -1) - '0';
            String actualString = word.substring(0, word.length()-1);

            res[indx -1] = actualString;
        }
        return String.join(" ",res);
    }
}