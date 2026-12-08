class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>() ;
        int n = numCourses ;
        for(int i=0 ; i<n ; i++) {
            graph.add(new ArrayList<>());
        }
        int indegree[] = new int[n];
        for(int arr[] : prerequisites) {
            int u = arr[0];
            int v = arr[1];
            graph.get(v).add(u);
            indegree[u]++;
        }
        
        Queue<Integer> q = new LinkedList<>();
        for(int i=0 ; i<n ; i++) {
            if(indegree[i] == 0) {
                q.offer(i);
            }
        }
        int order[] = new int[n];
        int count = 0 ;
        while(!q.isEmpty()) {
            int curr = q.poll() ;
            order[count++] = curr;
            for(int neighbour : graph.get(curr)) {
                indegree[neighbour]--;
                if(indegree[neighbour] == 0 ) q.offer(neighbour);
            }
        }
        return count == n ? order : new int[0];
    }
}