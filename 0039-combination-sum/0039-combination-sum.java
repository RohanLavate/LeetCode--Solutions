class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>>result=new ArrayList<>();
        ArrayList<Integer>list=new ArrayList<>();
        helper(0, target, candidates, list, result);
        return result;
      
    }
    public void helper(int index, int target, int[] candidates, ArrayList<Integer>list, List<List<Integer>>result){
        if(target==0){
            result.add(new ArrayList<>(list));
            return;
        }

        if(index==candidates.length || target<0){
            return;
        }
        
        list.add(candidates[index]);

        helper(index, target-candidates[index], candidates, list, result);

        list.remove(list.size()-1);

        helper(index+1, target, candidates, list, result);

    }
}