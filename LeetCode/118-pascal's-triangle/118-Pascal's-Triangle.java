class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res=new ArrayList<>();
        for(int row=0;row<numRows;row++){
            List<Integer> sets=new ArrayList<>();
            for(int col=0;col<=row;col++){
                sets.add(1);
            }
            for(int col=1;col<row;col++){
                int value=res.get(row-1).get(col-1)+res.get(row-1).get(col);
                sets.set(col,value);
            }
            res.add(sets);
        }
        return res;
    }
}