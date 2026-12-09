class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        ArrayList<Integer>list=new ArrayList<>();
       
        HashSet<List<Integer>>set=new HashSet<>();


        for(int i=0; i<nums.length-2; i++){
            // for(int j=i+1; j<nums.length; j++){
            //     for(int k=nums.length-1; k<nums.length; k++){
             int j=i+1;
             int k=nums.length-1;
                 while(j<k){
                    if(nums[i]+nums[j]+nums[k]==0){
                        ArrayList<Integer>temp=new ArrayList<>();
                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[k]);
                        Collections.sort(temp);

                        set.add(temp);
                        j++;
                        k--;
                    }
                    if(nums[i]+nums[j]+nums[k]<0){
                        j++;
                    }
                    if(nums[i]+nums[j]+nums[k]>0){
                        k--;
                    }
                    // j++;
                    // k--;
                }
            
        }
        
        List<List<Integer>>x=new ArrayList<>(set);

        return x;

        
    }
}