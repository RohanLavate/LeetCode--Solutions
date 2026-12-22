class Solution {
    public int jump(int[] nums) {
        if(nums.length==1){
            return 0;
        }
           int min=Integer.MAX_VALUE;
           int max=0;
           int jump=0;
           int curr=0;
           
           for(int i=0; i<nums.length; i++){
            // if(max>=nums.length-1){
            //     min=Math.min(min, i);
            //     return min;
            // }
            if(i==nums.length-1){
                return jump;
            }
              max =Math.max(max, i+nums[i]);
          //  int curr= i+max;
        //    curr=max;
            if(curr ==i){
                // curr=max;
                jump++;
                curr=max;
            }
            // max =Math.max(max, i+nums[i]);
           }
           return jump;
    }
}