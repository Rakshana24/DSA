class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int tar;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            tar=target-nums[i];
            if(map.containsKey(tar) ){
                return new int[]{map.get(tar),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }
}