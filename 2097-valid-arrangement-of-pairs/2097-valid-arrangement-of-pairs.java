class Solution {
    private List<int[]> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                start = node;
                break;
            }
        }

        dfs(start, graph);

        Collections.reverse(path);

        int[][] ans = new int[path.size()][2];
        for (int i = 0; i < path.size(); i++) {
            ans[i] = path.get(i);
        }

        return ans;
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> graph) {
        Deque<Integer> neighbors = graph.get(u);

        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v, graph);
            path.add(new int[]{u, v});
        }
    }
}