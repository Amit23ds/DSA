class Solution {
    int[][] directions={{1,1},{0,1},{1,0},{-1,0},{0,-1},{-1,-1},{1,-1},{-1,1}};
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n=grid.length;
        if(grid[0][0]!=0 || grid[n-1][n-1] != 0 || n==0) return -1;
        int[][] dist=new int[n][n];
        for (int[] row : dist) {
    Arrays.fill(row, Integer.MAX_VALUE);
}
        dist[0][0]=1;

        PriorityQueue<int[]> pq=new PriorityQueue<>(
                (a,b)-> Integer.compare(a[2],b[2])
                        );
        pq.add(new int[]{0,0,1});
        while(!pq.isEmpty()){
            int[] temp=pq.poll();
            int x=temp[0];
            int y=temp[1];
            int d=temp[2];
            if(d>dist[x][y]) continue;
            if(x==n-1 && y==n-1) return d;

            for(int[] dir:directions){
                int nx=x+dir[0];
                int ny=y+dir[1];

                if(nx>=0 && nx<n && ny>=0 && ny<n && grid[nx][ny]==0){
                    if(d+1<dist[nx][ny]){
                    dist[nx][ny]=d+1;
                    pq.add(new int[]{nx,ny,d+1});}
                }
            }
        }
        return -1;
    }
}