class Solution {
    public void setZeroes(int[][] arr) {
        int m=arr.length;
        int n=arr[0].length;
        HashSet<Integer> row=new HashSet<>();
        HashSet<Integer> col=new HashSet<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
            if(arr[i][j]==0){
                row.add(i);
                col.add(j);
            }
            }
        }
        for(int x: row){
            for(int j=0;j<n;j++){
                arr[x][j]=0;
            }


        }
       for(int x:col){
         for(int i=0;i<m;i++){
            arr[i][x]=0;
        }
       }
    }
}