class Solution {
    public int mostFrequentEven(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int result = -1;
        int maxCount = 0;

        for (int num : nums) {

            if (num % 2 == 0) {

                map.put(num, map.getOrDefault(num, 0) + 1);

                int count = map.get(num);

                if (count > maxCount) {
                    maxCount = count;
                    result = num;
                }
                else if (count == maxCount && num < result) {
                    result = num;
                }
            }
        }

        return result;
    }
}