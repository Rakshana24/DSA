class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        ArrayList<Integer> pos=new ArrayList<>();
        ArrayList<Integer> neg=new ArrayList<>();
        for(int j=0;j<n;j++){
           if(nums[j]>=0){
           pos.add(nums[j]);
           }
           else{
            neg.add(nums[j]);
           }
        }
        int m=0;
        for(int i=0;i<n;i+=2){
            nums[i]=pos.get(m);
            nums[i+1]=neg.get(m);
            m++;
        }
        return nums;
    }
}