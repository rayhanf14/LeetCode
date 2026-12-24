class Solution {
    public int bulbSwitch(int n) {
        // int[] bulbs = new int[n + 1];
        // Arrays.fill(bulbs, -1);
        // for(int i = 1; i <= n; i++){
        //     for(int j = i; j <= n; j = j + i){
        //         bulbs[j] *= -1;
        //     }
        // }
        // int ans = 0;
        // for(int i = 1; i <= n; i++){
        //     if(bulbs[i] == 1) ans++;
        // }
        // return ans;
        return (int) Math.sqrt(n);
    }
}