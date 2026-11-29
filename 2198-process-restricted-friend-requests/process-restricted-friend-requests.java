class Solution {

    int[] parent;
    int[] size;

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        size = new int[n];

        // Initially everyone is in their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already in the same group
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean restricted = false;

            // Check every restriction
            for (int[] r : restrictions) {

                int rootX = find(r[0]);
                int rootY = find(r[1]);

                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {

                    restricted = true;
                    break;
                }
            }

            if (restricted) {
                result[i] = false;
            } else {
                union(rootU, rootV);
                result[i] = true;
            }
        }

        return result;
    }

    // Find with path compression
    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Union by size
    private void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }
}
