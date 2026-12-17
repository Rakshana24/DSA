class Solution {
    public List<String> generateParenthesis(int n) {
        StringBuffer sb=new StringBuffer();
        List<String> ans=new ArrayList<>();
        solve(n,sb,ans,0,0);
        return ans;
    }
    public static void solve(int n, StringBuffer sb,List<String> ans, int open , int close){
        if(sb.length()==n*2){
            String str=sb.toString();
            ans.add(str);
            return;
        }
        if(open<n){
            sb.append("(");
            solve(n,sb,ans,open+1,close);
            sb.deleteCharAt(sb.length()-1);

        }
        if(open>close ){
            sb.append(")");
    
            solve(n,sb,ans,open,close+1);
            sb.deleteCharAt(sb.length()-1);
        }

    }
}