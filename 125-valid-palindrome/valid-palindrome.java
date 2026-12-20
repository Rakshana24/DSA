class Solution {
    public boolean isPalindrome(String s) {
        int n=s.length();
        StringBuffer sb=new StringBuffer();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(!Character.isLetterOrDigit(ch)){
                continue;
            }
            sb.append(Character.toLowerCase(s.charAt(i)));
        }
        StringBuffer rev=new StringBuffer(sb).reverse();
        if(sb.toString().equals(rev.toString())){
            return true;
        }
        else{
            return false;
        }
    }
}