class Solution {
    public void sortColors(int[] nums) {
       int n=nums.length;
       HashMap<Integer,Integer> map=new HashMap<>(); 
       map.put(0,0);
       map.put(1,0);
       map.put(2,0);
       for(int i=0;i<n;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
       }
       int k=0;
       for(int i=0;i<3;i++){
        for(int j=0;j<map.get(i);j++){
            nums[k++]=i;
        }
       }
    }
}