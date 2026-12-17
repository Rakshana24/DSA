class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> temp=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        int[] used=new int[nums.length];
        solve(0,nums,temp,ans,used);
        return ans;
    }
    private void solve(int l,int[] nums,List<Integer> temp,List<List<Integer>> ans,int[] used){
        if(l==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]==1) continue;
            used[i]=1;
            temp.add(nums[i]);
            solve(l+1,nums,temp,ans,used);
            used[i]=0;
            temp.remove(temp.size()-1); 
        }
    }
}