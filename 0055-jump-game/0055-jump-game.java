class Solution {
    public boolean canJump(int[] nums) {
        
        // nums[0]=nums[0];
        // for(int i=1; i<nums.length; i++){
        //     // for(int j= i+1; j<nums.length; j++){
        //         if(nums[i-1]<nums[i] || nums[i-1]<=1){
        //             return true;
        //         }
        //     }
        // // }
        int maxIndex=0;
        for(int i=0; i<nums.length; i++){
            if(i>maxIndex){
                return false;
            }
            maxIndex =Math.max(maxIndex,i+nums[i]);
            
        }
        // if(i==nums.length-1){
        //     return true;
        // }
        return true;
    }
}