class Solution {
    public static boolean check(int mid, int[] arr,int k){
        int seg=1;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum>mid){
                seg++;
                sum=arr[i];
            }
        }
        if(seg<=k){
            return true;
        }
        else{
            return false;
        }
    }
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int lo=0;
        int hi=0;
        int sum=0;
        for(int i=0;i<n;i++){
            if(nums[i]>lo){
                lo=nums[i];
            }
            sum+=nums[i];
        }
        hi=sum;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(check(mid,nums,k)){
                hi=mid-1;
            }
            else{
                 lo=mid+1;
            }
        }
        return lo;
    }
}