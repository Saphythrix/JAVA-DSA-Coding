class Solution {
    public int minBitFlips(int start, int goal) {
        int res=0;
        while(start>0 || goal>0){
            int bit1=start%2;
            int bit2=goal%2;
            if((bit1^bit2)==1){
                res++;
            }
            start=start/2;
            goal=goal/2;
        }
        return res;
        
    }
}