class Solution {
    public int maximalSquare(char[][] matrix) {
        int m  = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(matrix[i][j] == '0'){
                    dp[i][j] = Math.max(0, dp[i][j]);
                }else{
                    if(i > 0 && j > 0){
                        dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i][j - 1], dp[i - 1][j]));
                    } 
                    else dp[i][j] = 1;
                }
            }
        }
        int ma = -1;
        for(int[] x: dp){
            for(int t: x){
                ma = Math.max(t, ma);
            }
        }
        return ma*ma;
    }
}