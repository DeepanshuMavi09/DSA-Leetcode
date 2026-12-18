import java.util.*;

class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int cutOffTree(List<List<Integer>> forest) {
        int m = forest.size();
        int n = forest.get(0).size();

        // 1. Collect all trees: {height, row, col}
        List<int[]> trees = new ArrayList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int val = forest.get(r).get(c);
                if (val > 1) {
                    trees.add(new int[]{val, r, c});
                }
            }
        }

        // 2. Sort trees by height ascending
        trees.sort(Comparator.comparingInt(a -> a[0]));

        // 3. Walk from (0, 0) to each tree in order using BFS
        int curR = 0, curC = 0;
        int totalSteps = 0;

        for (int[] tree : trees) {
            int targetR = tree[1];
            int targetC = tree[2];
            int dist = bfs(forest, m, n, curR, curC, targetR, targetC);
            if (dist == -1) return -1;

            totalSteps += dist;
            curR = targetR;
            curC = targetC;
        }

        return totalSteps;
    }

    private int bfs(List<List<Integer>> forest, int m, int n, int sr, int sc, int tr, int tc) {
        if (sr == tr && sc == tc) return 0;

        boolean[][] visited = new boolean[m][n];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{sr, sc});
        visited[sr][sc] = true;

        int steps = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            steps++;
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();
                for (int[] d : DIRS) {
                    int nr = cur[0] + d[0];
                    int nc = cur[1] + d[1];

                    if (nr < 0 || nr >= m || nc < 0 || nc >= n || visited[nr][nc] || forest.get(nr).get(nc) == 0) {
                        continue;
                    }
                    if (nr == tr && nc == tc) return steps;

                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        return -1;
    }
}