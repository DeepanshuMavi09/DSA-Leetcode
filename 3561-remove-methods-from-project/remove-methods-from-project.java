import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        List<List<Integer>> graph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] inv : invocations) {
            graph.get(inv[0]).add(inv[1]);
        }

        // 1. Mark all suspicious methods reachable from k
        boolean[] suspicious = new boolean[n];
        dfs(k, graph, suspicious);

        // 2. Check if any non-suspicious method invokes a suspicious one
        boolean canRemove = true;
        for (int[] inv : invocations) {
            if (!suspicious[inv[0]] && suspicious[inv[1]]) {
                canRemove = false;
                break;
            }
        }

        // 3. Build the result list
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!canRemove || !suspicious[i]) {
                result.add(i);
            }
        }

        return result;
    }

    private void dfs(int node, List<List<Integer>> graph, boolean[] suspicious) {
        suspicious[node] = true;
        for (int next : graph.get(node)) {
            if (!suspicious[next]) {
                dfs(next, graph, suspicious);
            }
        }
    }
}