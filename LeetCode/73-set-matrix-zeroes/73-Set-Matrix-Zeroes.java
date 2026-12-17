class Solution {
    public void setZeroes(int[][] matrix) {
        boolean[] rowMarker=new boolean[matrix.length];
        boolean[] colMarker=new boolean[matrix[0].length];
        for(int row=0;row<matrix.length;row++){
            for(int col=0;col<matrix[row].length;col++){
                if(matrix[row][col]==0){
                    rowMarker[row]=true;
                    colMarker[col]=true;
                }
            }
        }
        for(int row=0;row<matrix.length;row++){
            for(int col=0;col<matrix[0].length;col++){
                if(rowMarker[row] || colMarker[col]){
                    matrix[row][col]=0;
                }
            }
        }
    }

}