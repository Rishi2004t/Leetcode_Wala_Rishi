import java.util.*;

class Solution {

    public int[] sortItems(
        int n, int m, int[] group,
        List<List<Integer>> beforeItems) {

        int totalGroups = m;

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[totalGroups];

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < totalGroups; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        // Build graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                int g1 = group[prev];
                int g2 = group[i];

                if (g1 != g2) {
                    groupGraph[g1].add(g2);
                    groupIndegree[g2]++;
                }
            }
        }

        // Topological sorting
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree);

        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree);

        if (groupOrder.size() != totalGroups ||
            itemOrder.size() != n) {
            return new int[0];
        }

        // Group sorted items
        List<Integer>[] groupedItems = new ArrayList[totalGroups];

        for (int i = 0; i < totalGroups; i++) {
            groupedItems[i] = new ArrayList<>();
        }

        for (int item : itemOrder) {
            groupedItems[group[item]].add(item);
        }

        // Build final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems[g]) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}