import java.util.*;

class Solution {

    int[] parent;
    int[] size;

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];
        size = new int[n];

        // Step 1: Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Step 2: Connect all swappable indices
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b);
        }

        // Step 3: Group indices by their root
        List<Integer>[] groups = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            int root = find(i);

            if (groups[root] == null) {
                groups[root] = new ArrayList<>();
            }

            groups[root].add(i);
        }

        // Step 4: Sort characters inside each group
        char[] result = s.toCharArray();

        for (int i = 0; i < n; i++) {

            if (groups[i] == null) {
                continue;
            }

            List<Integer> indices = groups[i];

            char[] chars = new char[indices.size()];

            for (int j = 0; j < indices.size(); j++) {
                chars[j] = s.charAt(indices.get(j));
            }

            Arrays.sort(chars);

            // Put smallest characters at smallest indices
            for (int j = 0; j < indices.size(); j++) {
                result[indices.get(j)] = chars[j];
            }
        }

        return new String(result);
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