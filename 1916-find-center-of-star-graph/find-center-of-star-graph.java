class Solution {
    public int findCenter(int[][] edges) {
        HashSet<Integer> set=new HashSet<>();
        for(int[] x:edges){
            set.add(x[0]);
            set.add(x[1]);
        }
        int n=set.size();

        int[] indegree=new int[n+1];
        Arrays.fill(indegree,0);
        for(int[] x:edges){
            indegree[x[0]]++;
            indegree[x[1]]++;
        }
        int max=0;
        int ans=0;
        for(int i=0;i<n+1;i++){
            if(max<indegree[i]){
                max=indegree[i];
                ans=i;
            }
        }
        return ans;
    }
}