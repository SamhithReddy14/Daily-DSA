class Solution {
    public int[] gardenNoAdj(int n, int[][] paths) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>() ;
        for(int i=0 ; i<n ; i++) {
            graph.add(new ArrayList<>());
        }
        for(int[] arr : paths) {
            int u = arr[0]-1;
            int v = arr[1]-1;
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        int color[] = new int[n];
        Arrays.fill(color,-1);
        return dfs(0,graph,color,4,n);
    }
    public int[] dfs(int node , ArrayList<ArrayList<Integer>> graph , int[] color , int flowers , int n) {
        if(node == n) {
            return color ;
        }
        for(int i=1 ; i<=flowers ; i++) {
            if(isSafe(node,i,graph,color)) {
                color[node] = i ;
                break;
            }
        }
        return dfs(node+1,graph,color,flowers,n);
    }
    public boolean isSafe(int node , int i , ArrayList<ArrayList<Integer>> graph , int[] color) {
        for(int neighbour : graph.get(node)) {
            if(color[neighbour] == i) {
                return false ;
            }
        }
        return true ;
    }
}