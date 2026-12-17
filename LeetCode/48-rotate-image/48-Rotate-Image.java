class Solution {
    public void rotate(int[][] mat) {
        for(int row=0;row<mat.length;row++){
            for(int col=row+1;col<mat.length;col++){
                int temp=mat[row][col];
                mat[row][col]=mat[col][row];
                mat[col][row]=temp;
            }
            int left=0;
            int right=mat.length-1;
            while(left<right){
                int temp=mat[row][left];
                mat[row][left]=mat[row][right];
                mat[row][right]=temp;
                left++;
                right--;
            }
        }
    }
}