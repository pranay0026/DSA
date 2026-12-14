class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res=new ArrayList<>();
        int top=0;
        int left=0;
        int right=matrix[0].length-1;
        int bottom=matrix.length-1;
        while(top<=bottom && left<=right){
            for(int ele=left;ele<=right;ele++){
                res.add(matrix[top][ele]);
            }
            top++;
            for(int ele=top;ele<=bottom;ele++){
                res.add(matrix[ele][right]);
            }
            right--;
            if(top<=bottom){
                for(int ele=right;ele>=left;ele--){
                    res.add(matrix[bottom][ele]);
                }
            }
            bottom--;
            if(left<=right){
                for(int ele=bottom;ele>=top;ele--){
                    res.add(matrix[ele][left]);
                }
            }
            left++;
        }
        return res;
    }
}