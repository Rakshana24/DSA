class Solution {
    public List<List<Integer>> combinationSum2(int[] arr, int target) {

        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(arr);

        solve(0, target, arr, temp, ans);

        return new ArrayList<>(ans);
    }

    private void solve(int start,int target, int[] arr,List<Integer> temp ,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=start;i<arr.length;i++){
            if(i>start && arr[i]==arr[i-1]){
                continue;
            }
            if(arr[i]>target){
                break;
            }
            temp.add(arr[i]);
            solve(i+1,target-arr[i],arr,temp,ans);
            temp.remove(temp.size()-1);
        }
    }
}