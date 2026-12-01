class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];

        for(int i = 1; i <= n; i++){
            parent[i] = i;
        }

        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];

            int rootU = findRoot(u, parent);
            int rootV = findRoot(v, parent);

            if(rootU == rootV) return edge;

            parent[rootV] = rootU;
        }

        return new int[]{};


    }

    public int findRoot(int x, int[] parent){
        if(parent[x] == x) return x;

        return findRoot(parent[x], parent);
    }
}
