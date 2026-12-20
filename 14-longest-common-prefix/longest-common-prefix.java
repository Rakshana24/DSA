class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuffer sb=new StringBuffer();
        int min=Integer.MAX_VALUE;
        int n=strs.length;
        for(int i=0;i<n;i++){
            if(strs[i].length()<min){
                min=strs[i].length();
            }
        }
        
        boolean bol=true;
        for(int i=0;i<min;i++){
            char ch=strs[0].charAt(i);
            for(int j=1;j<n;j++){
                if(strs[j].charAt(i)!=ch){
                    bol=false;
                }
            }
            if(bol==false){
                break;
            }
            sb.append((ch));
        }
        return sb.toString();
    }
}