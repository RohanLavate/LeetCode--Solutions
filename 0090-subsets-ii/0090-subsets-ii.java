class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>result= new ArrayList<>();
        result.add(new ArrayList<>());

        for(int num:nums){
            int curr=result.size();
            for(int j=0; j<curr; j++){
            ArrayList<Integer>list=new ArrayList<>(result.get(j));
            list.add(num);
            result.add(list);
            }
        }

        
        return new ArrayList<>(new HashSet<>(result));
        
    }
}