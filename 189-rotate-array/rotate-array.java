class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        int m=n-1;
        if(k>n){
            k=k%n;
        }
        for(int i=0;i<n/2;i++){
           int temp=nums[i];
           nums[i]=nums[m];
           nums[m]=temp;
           m--;
        }
        int m1=k-1;
        for(int i=0;i<k/2;i++){
        int temp=nums[i];
        nums[i]=nums[m1];
        nums[m1]=temp;
        m1--;
        }
        int m2=n-1;
        for(int i=k;i<k+(n-k)/2;i++){
            int temp=nums[i];
            nums[i]=nums[m2];
            nums[m2]=temp;
            m2--;
        }
    }

}