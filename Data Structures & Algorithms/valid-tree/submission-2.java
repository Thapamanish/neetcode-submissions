class Solution {
    public boolean validTree(int n, int[][] edges) {
        int[] parent = new int[n];

        for(int i = 0; i < n; i++){
            parent[i] = i;
        }

        int components = n;

        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];

            int rootU = find(u, parent);
            int rootV = find(v, parent);

            if(rootU == rootV) return false;

            parent[rootV] = rootU;
              components--;
        }
        return components == 1;
    }

    public int find(int x, int[] parent){
        if(x == parent[x]) return x;

        return find(parent[x], parent);
    }
}
