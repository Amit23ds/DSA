class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n=heights.length;
        int m=heights[0].length;

        int[][] dist=new int[n][m];

        for(int[] row:dist){
            Arrays.fill(row,Integer.MAX_VALUE);
        }
        dist[0][0]=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->
                                Integer.compare(a[2],b[2]));

        pq.add(new int[]{0,0,0});

        while(!pq.isEmpty()){
            int[] temp=pq.poll();

            int x=temp[0];
            int y=temp[1];
            int diff=temp[2];

            if(x==n-1 && y==m-1) return diff;

            int[] dx={-1,1,0,0};
            int[] dy={0,0,-1,1};

            for(int d=0;d<4;d++){
                int nx=x+dx[d];
                int ny=y+dy[d];

                if(nx>=0 && nx<n && ny>=0 && ny<m){
                    int t=Math.abs(heights[x][y]-heights[nx][ny]);
                    int k=Math.max(t,diff);
                    if(k<dist[nx][ny]){
                        dist[nx][ny]=k;
                        pq.add(new int[]{nx,ny,k});
                    }
                }
            }
        }
        return 0;

    }
}