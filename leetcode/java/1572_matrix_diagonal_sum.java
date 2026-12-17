class Solution {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        int max=mat.length-1;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if((i==j)||(i+j==max)){
                    sum+=mat[i][j];
                }
            }
        }return sum;
    }
}