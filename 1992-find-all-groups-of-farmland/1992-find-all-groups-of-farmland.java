//BFS: 
//T.C: O(m*n)
//S.C: O(m*n)
class Solution1 {
    List<List<Integer>>mat;
    int m;
    int n;
    public int[][] findFarmland(int[][] land) {
        mat = new ArrayList<>();
        m = land.length;
        n = land[0].length;

        boolean vis[][] = new boolean[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(!vis[i][j] & land[i][j] == 1){
                    // mat.add(new ArrayList<>(Arrays.asList(i,j)));
                    bfs(vis, land, i, j);
                }
            }
        } 

        int ans[][] = new int[mat.size()][4];
        for(int i=0; i<mat.size(); i++){
            for(int j=0; j<4; j++){
                ans[i][j] = mat.get(i).get(j);
            }
        }
        return ans;
    }

    public void bfs(boolean vis[][], int land[][], int r, int c){
        Queue<List<Integer>>queue = new LinkedList<>();
        queue.offer(Arrays.asList(r, c));
        List<Integer>top= new ArrayList<>();

        while(!queue.isEmpty()){
            top = queue.poll();
            int i = top.get(0);
            int j = top.get(1);
            vis[i][j] = true;
            int nr = i+1;
            int nc = j+1;

            if(nr<m && land[nr][j] == 1 && !vis[nr][j]){queue.offer(Arrays.asList(nr, j));vis[nr][j] = true;}
            if(nc<n && land[i][nc] == 1 && !vis[i][nc]){queue.offer(Arrays.asList(i, nc));vis[i][nc] = true;}
        }
        if(top.size() != 0)
        mat.add(new ArrayList<>(Arrays.asList(r, c, top.get(0), top.get(1))));
    }
}

// 0-> forestland
// 1-> farmland

//BFS: 
//T.C: O(m*n)
//S.C: O(m*n)
class Solution {
    int m;
    int n;
    int maxr;
    int maxc;
    List<int[]> ans;
    public int[][] findFarmland(int[][] land) {
        // mat = new ArrayList<>();
        m = land.length;
        n = land[0].length;

        ans = new ArrayList<>();
        boolean vis[][] = new boolean[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(!vis[i][j] && land[i][j] == 1){   
                    maxr = i;
                    maxc = j;
                    dfs(vis, land, i, j);

                    ans.add(new int[]{i, j, maxr, maxc});
                }
            }
        } 

        return ans.toArray(new int[ans.size()][]);
    }

    public void dfs(boolean vis[][], int [][]land, int i, int j){
        if(i>=m || j>=n || vis[i][j] || land[i][j] == 0)return;
        vis[i][j] = true;
        maxr = Math.max(maxr, i);
        maxc = Math.max(maxc, j);
        dfs(vis, land, i+1, j);
        dfs(vis, land, i, j+1);
    }
    
}
