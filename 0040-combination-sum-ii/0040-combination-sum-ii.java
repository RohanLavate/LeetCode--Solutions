class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        ArrayList<Integer>list=new ArrayList<>();
        HashSet<List<Integer>>result= new HashSet<>();
     //   List<List<Integer>>x=new ArrayList<>(result);
        
        helper(0, target, candidates, list, result);
       return new ArrayList<>(result);
    }

    public void helper(int index, int target, int[] candidates, ArrayList<Integer>list, HashSet<List<Integer>>result ){

        if(target==0){
            result.add(new ArrayList<>(list));
            return;
        }
        if(index==candidates.length || candidates[index]>target){
            return;
        }

        list.add(candidates[index]);
        helper(index+1, target-candidates[index], candidates, list, result);
        list.remove(list.size()-1);
         while (index + 1 < candidates.length && candidates[index] == candidates[index + 1]) {
            index++;
        }

        helper(index+1, target, candidates, list, result);
    }
}