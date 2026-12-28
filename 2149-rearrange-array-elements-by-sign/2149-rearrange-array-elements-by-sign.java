class Solution {
    public int[] rearrangeArray(int[] nums){
        //int arr[]=new int[nums.length];
        //int x[]=new int[nums.length];
        ArrayList<Integer>arr=new ArrayList<>();
        ArrayList<Integer>x=new ArrayList<>();

        for(int i=0; i<nums.length; i++){
            if(nums[i]<0){
                arr.add(nums[i]);
                
            }
        }
        for(int i=0; i<nums.length; i++){
            if(nums[i]>0){
                x.add(nums[i]);
                
            }
        }
        int target[]=new int[arr.size()+x.size()];
        
        int evenIndex=0;
        for(int y:x){
            target[evenIndex]=y;
            evenIndex += 2;
        }

        int OddIndex=1;
        for(int num:arr){
            target[OddIndex]=num;
            OddIndex += 2;
        }
        
        return target;
    }
}