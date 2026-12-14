class Solution {
    public List<Integer> getRow(int n) {
        List<List<Integer>> ans=new ArrayList<>();
        n=n+1;
        for(int i=0;i<n;i++){
            ans.add(new ArrayList<>());
        
        for(int j=0;j<=i;j++){
            if(j==i || j==0){
                ans.get(i).add(1);
            }
            else{
                int sum=ans.get(i-1).get(j-1)+ans.get(i-1).get(j);
                ans.get(i).add(sum);
            }
        }
    }
    return ans.get(n-1);
    }
}