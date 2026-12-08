class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0;i<n;i++){
           sum+=nums[i];
        }
        long min=Long.MAX_VALUE;
        long cal;
        int ans=0;
        long prefix=0;
        for(int i=0;i<n;i++){
            prefix+=nums[i];
            long lef=prefix/(i+1);
            long rig=(i==n-1)?0:((sum-prefix)/(n-i-1));
            cal=Math.abs(lef-rig);
            if(cal<min){
                ans=i;
                min=cal;
            }
        }
        return ans;
    }
}