class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length;
        int left=0;
        int right=n-1;
        int sum=0;
        int[] ans=new int[2];
        while(left<right){
            sum=numbers[left]+numbers[right];
            if(sum>target){
                right--;

            }
            else if(sum<target){
                left++;
            }
            if(sum==target){
               ans[0]=left+1;
               ans[1]=right+1;
               break;
            }
        }
        return ans;
        
    }
}