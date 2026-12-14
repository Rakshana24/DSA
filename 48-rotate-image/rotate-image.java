class Solution {
    public void rotate(int[][] arr) {
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i>j){
                    continue;
                }
               int temp=arr[i][j];
               arr[i][j]=arr[j][i];
               arr[j][i]=temp;
            }
        }
        for(int i=0;i<n;i++){
            int right=n-1;
            for(int j=0;j<n/2;j++){
               int temp=arr[i][j];
               arr[i][j]=arr[i][right];
               arr[i][right]=temp;
               right--;
            }
        }
    }
}