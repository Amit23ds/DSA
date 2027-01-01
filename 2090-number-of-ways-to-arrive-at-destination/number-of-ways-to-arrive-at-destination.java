class Solution {
    int MOD=1_000_000_007;
    public int countPaths(int n, int[][] roads) {
        Map<Integer,List<int[]>> adj=new HashMap<>();

        for(int i=0;i<n;i++){
            adj.put(i,new ArrayList<>());
        }
        for(int[] x:roads){
            int u=x[0], v=x[1], t=x[2];
            adj.get(u).add(new int[]{v,t});
            adj.get(v).add(new int[]{u,t});
        }
        PriorityQueue<long[]> pq=new PriorityQueue<>(
                                    (a,b)->Long.compare(a[0],b[0]));
        
        long[] res=new long[n];
        int[] dist=new int[n];

        Arrays.fill(res,Long.MAX_VALUE);
        res[0]=0;
        dist[0]=1;
        pq.offer(new long[]{0,0});

        while(!pq.isEmpty()){
            long[] curr=pq.poll();
            long t=curr[0];
            int node=(int)curr[1];

            if(t>res[node]) continue;

            for(int[] it:adj.get(node)){
                int adjNode=it[0];
                int Time=it[1];

                if(t+Time<res[adjNode]){
                    res[adjNode]=t+Time;
                    dist[adjNode]=dist[node];
                    pq.offer(new long[]{res[adjNode],adjNode});
                }else if(t+Time==res[adjNode]){
                    dist[adjNode]=(dist[adjNode]+dist[node])%MOD;
                }
            }
        }
        return dist[n-1];
    }
}