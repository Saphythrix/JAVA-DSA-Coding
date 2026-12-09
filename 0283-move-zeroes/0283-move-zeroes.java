class Solution {
    public void moveZeroes(int[] nums) {
        int cm=0;
        int o=0;
        while(o<nums.length){
            if(nums[o]!=0){
                int temp=nums[o];
                nums[o]=nums[cm];
                nums[cm]=temp;
                
                o++;
                cm++;
            }else{
                o++;
            } 
        }
    }
}