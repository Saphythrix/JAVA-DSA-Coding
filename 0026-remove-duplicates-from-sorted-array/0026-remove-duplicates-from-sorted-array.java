class Solution {
    public int removeDuplicates(int[] nums) {
        int k=1,cm=0,o=0;
        while(o<nums.length){
            if(nums[cm]!=nums[o]){
                int temp=nums[cm+1];
                nums[cm+1]=nums[o];
                nums[o]=temp;
                cm++;
                k++;
            }
            o++;
        }
        return k;
    }
}