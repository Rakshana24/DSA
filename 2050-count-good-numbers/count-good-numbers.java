class Solution {
    static final long MOD=1000000007;
    public long pow(long base,long exp){
        long ans=1;
        while(exp>0){
            if(exp%2==1){
                ans=(ans*base)%MOD;
            }
            base=(base * base)%MOD;
            exp=exp/2;
        }
        return ans;
    }
    public int countGoodNumbers(long n) {
        long e=(n+1)/2;
        long odd=n/2;
        return (int)((pow(5,e)*pow(4,odd))%MOD);
    }
}   