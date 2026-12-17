class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<Integer> temp=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        solve(0,target,arr,temp,ans);
        return ans;
    }
    private void solve(int i,int target,int[] arr,List<Integer> temp,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i==arr.length){
            return;
        }
        if(arr[i]<=target){
            temp.add(arr[i]);
            solve(i,target-arr[i],arr,temp,ans);
            temp.remove(temp.size()-1);
        }
        solve(i+1,target,arr,temp,ans);
    }
}