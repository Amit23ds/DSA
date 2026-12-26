class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        int[] arr=new int[101];
        Arrays.fill(arr,0);
        for(int it:bulbs){
            if(arr[it]==0){
                arr[it]=1;
            }else if(arr[it]==1){
                arr[it]=0;
            }
        }
        for(int i=1;i<101;i++){
            if(arr[i]==1){
                ans.add(i);
            }
        }
        return ans;
    }
}