class Solution {
    public boolean canJump(int[] nums) {
        int dest=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(dest<i){
                return false;
            }
            int jump=i+nums[i];
            dest=Math.max(dest,jump);
            if(dest>=n-1){
                return true;
            }
        }
        return true;
    }
}