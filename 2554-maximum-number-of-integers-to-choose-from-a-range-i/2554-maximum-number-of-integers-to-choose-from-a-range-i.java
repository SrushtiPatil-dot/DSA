class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        boolean[] isBanned = new boolean[n + 1];
        for(int b: banned){
            if(b <= n){
                isBanned[b] = true;
            }
        }

        int count = 0;
        int sum = 0;

        for(int i=1; i<=n; i++){
            if(isBanned[i]) continue;
            if(sum + i >maxSum) break;
            sum += i;
            count++;
        }

        return count;
    }
}