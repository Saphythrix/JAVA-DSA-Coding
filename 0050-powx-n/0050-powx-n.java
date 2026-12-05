class Solution {
    public double myPow(double x, int n) {
        long m=1000000007;
        long sign=Math.abs((long)n);
        double ans=1.0;      
        while(sign>0){
            if(sign%2!=0){
                ans=(ans*x)%m;
            }
            x=(x*x)%m;
            sign/=2;
        }
        if(n<0){
            return 1.0/ans;
        }
        return ans;
    }
}