class Solution {
    public boolean isArraySpecial(int[] nums) {
        if(nums.length==1){
            return true;
        }
        
        for(int i=0; i<nums.length; i+=2){
          for(int j=1; j<nums.length; j+=2){
            if(nums[i]%2==0 && nums[j]%2==0){
                return false;
            }
            if(nums[i]%2!=0 && nums[j]%2!=0){
                return false;
            }
          }
        }
          return true;
    }
}