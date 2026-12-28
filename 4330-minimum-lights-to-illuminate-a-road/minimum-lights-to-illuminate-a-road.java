class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark coverage from existing working bulbs using a difference array.
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Scan left-to-right; whenever position i is uncovered, place an
        //    additional bulb at min(n - 1, i + 1) (covers up to i + 2).
        int additional = 0;
        int coverage = 0;
        int i = 0;

        while (i < n) {
            coverage += diff[i];
            if (coverage > 0) {
                i++;
                continue;
            }

            additional++;
            int bulbPos = Math.min(n - 1, i + 1);
            int coverEnd = Math.min(n - 1, bulbPos + 1);

            // Advance past all positions covered by this new bulb, accumulating
            // any existing difference-array deltas along the way.
            i++;
            while (i <= coverEnd) {
                coverage += diff[i];
                i++;
            }
        }

        return additional;
    }
}