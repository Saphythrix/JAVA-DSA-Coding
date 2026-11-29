class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int num=x,sum=0;
        while(num>0){
            int d=num%10;
            sum+=d;
            num=num/10;
        }
        if(x%sum==0)
        return sum;
        return -1;
    }
}