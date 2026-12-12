class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int m=boxGrid.length;
        int n=boxGrid[0].length;
        char[][] rot=new char[n][m];
        
          for(int i = 0; i < m; i++) {
            int empty=n-1;
            for(int j = n-1; j>=0; j--) {
                if(boxGrid[i][j]=='*'){
                    empty=j-1;
                }
                if(boxGrid[i][j]=='#'){
                    boxGrid[i][j]='.';
                    boxGrid[i][empty]='#';
                    empty--;
                }
                
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                rot[j][m-i-1]=boxGrid[i][j];
            }
        }
        
        return rot;
    }
}