class Solution {
    public List<Integer>generateRow(int row){
        long ans=1;
        ArrayList<Integer>list=new ArrayList<>();
        list.add(1);
        for(int i=1; i<row; i++){
            ans=ans*(row-i);
            ans=ans/i;

            list.add((int)ans);
        }
        return list;

   }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>ans=new ArrayList<>();

        for(int i=1; i<=numRows; i++){
            ans.add(generateRow(i));
        }
     return ans;
    }
}