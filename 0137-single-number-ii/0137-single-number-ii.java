class Solution {
    public int singleNumber(int[] nums) {
        int count=0;
        int i=0;
        while(i<nums.length){
        for(int j=0; j<nums.length; j++){
            //count=0;
            if(nums[i]==nums[j]){
                count++;
            }
           
            
           
        }
        if(count==1){
                return nums[i];
        }
        count=0;
         
        i++;
     }


       
        return -1;
    }
}