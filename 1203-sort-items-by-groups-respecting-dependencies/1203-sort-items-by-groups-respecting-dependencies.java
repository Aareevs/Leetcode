class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create two graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Indegree arrays
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item-level dependency
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group-level dependency
                if (group[prev] != group[i]) {

                    groupGraph.get(group[prev]).add(group[i]);

                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topological sort of groups
        List<Integer> sortedGroups =
            topologicalSort(groupGraph, groupIndegree, m);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 5: Topological sort of items
        List<Integer> sortedItems =
            topologicalSort(itemGraph, itemIndegree, n);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Step 6: Group sorted items together
        List<List<Integer>> orderedGroups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            orderedGroups.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            orderedGroups.get(group[item]).add(item);
        }

        // Step 7: Build final answer using group order
        int[] ans = new int[n];
        int index = 0;

        for (int g : sortedGroups) {

            for (int item : orderedGroups.get(g)) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    // Kahn's Algorithm (BFS Topological Sort)
    private List<Integer> topologicalSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size
    ) {

        Queue<Integer> queue = new LinkedList<>();

        // Add all nodes having indegree 0
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();

            result.add(node);

            for (int neighbour : graph.get(node)) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    queue.offer(neighbour);
                }
            }
        }

        return result;
    }
}