class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer>count=new HashMap<>();
        ArrayList<Integer>ans= new ArrayList<>();

        for(int num: nums){
            count.put(num, count.getOrDefault(num,0)+1);
        }

       
    for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
    
        if (entry.getValue() > nums.length / 3) {
    
        ans.add(entry.getKey());
    }
}

        return ans;

        
    }
}