class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> temp=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
        solve(0,nums,temp,ans);
        return ans;
    }
    private static void solve(int start,int[] nums,List<Integer> temp,List<List<Integer>> ans){
        
        ans.add(new ArrayList<>(temp));
    
        for(int i=start;i<nums.length;i++){
            if(i>start && nums[i]==nums[i-1]){
                continue;
            }
            temp.add(nums[i]);
            solve(i+1,nums,temp,ans);
            temp.remove(temp.size()-1);
        }
    }
}