class Solution {
    public int maxDifference(String s) {
        int maxOdd = 0;
        int minEven = Integer.MAX_VALUE;
        Map<Character, Integer> map = new HashMap<>();

        for(char c: s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(int freq:map.values()){
            if(freq%2 == 0){
                minEven = Math.min(minEven, freq);
            }
            else{
                maxOdd = Math.max(maxOdd, freq);
            }
        }
        return maxOdd - minEven;
    }
}