class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<=rowIndex;i++){
            List<Integer> curr=new ArrayList<>();
            for(int j=0;j<=i;j++){
                curr.add(1);
            }
            for(int j=1;j<i;j++){
                int val=res.get(i-1).get(j-1)+res.get(i-1).get(j);
                curr.set(j,val);
            }
            res.add(curr);
        }
        return res.get(rowIndex);
    }
}