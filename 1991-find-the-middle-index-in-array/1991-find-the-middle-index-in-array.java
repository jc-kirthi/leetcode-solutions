class Solution {
    public int findMiddleIndex(int[] nums) {
        for(int i=1;i<nums.length;i++)
              nums[i]=nums[i]+nums[i-1]; 

                if (nums[nums.length - 1] - nums[0] == 0) 
            return 0;


        for(int i=1;i<nums.length-1;i++){
           
            if(nums[i - 1] == (nums[nums.length - 1] - nums[i]))
            return i;
        }   

        if (nums.length > 1 && nums[nums.length - 2] == 0) 
        return nums.length - 1; 

        return -1;   
    }
}