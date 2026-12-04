class Solution {
    public boolean areNumbersAscending(String s) {
        String[] word = s.split(" ");
        int prev = 0;
        for(String w : word){
            if(Character.isDigit(w.charAt(0))){
                int num = Integer.parseInt(w);

                if(num <= prev){
                    return false;
                }
                prev = num;
            }
        }
        return true;
    }
}