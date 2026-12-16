class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>result= new ArrayList<>();
            result.add(new ArrayList<>());

          
          for(int num:nums){
            int currSize=result.size();
            for(int j=0; j<currSize; j++){
                ArrayList<Integer>list=new ArrayList<>(result.get(j));
                list.add(num);
                result.add(list);
            }
          }
        
        return new ArrayList<>(new HashSet<>(result));
    }
}