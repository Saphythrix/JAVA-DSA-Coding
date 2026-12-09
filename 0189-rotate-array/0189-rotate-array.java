class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        int count=0;
        for(int start=0;count<n;start++){
            int curr=start;
            int prev=nums[curr];
            do{
                int next=(curr+k)%n;
                int temp=nums[next];

                nums[next]=prev;
                prev=temp;

                curr=next;
                count++;
            }while(curr!=start);
        }
    }
}