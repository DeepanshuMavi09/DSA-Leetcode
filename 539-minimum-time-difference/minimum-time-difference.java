class Solution {
    public int findMinDifference(List<String> timePoints) {
        if (timePoints.size() > 1440) {
            return 0;
        }

        boolean[] seen = new boolean[1440];
        for (String time : timePoints) {
            int minutes = Integer.parseInt(time.substring(0, 2)) * 60
                        + Integer.parseInt(time.substring(3, 5));
            if (seen[minutes]) {
                return 0;
            }
            seen[minutes] = true;
        }

        int first = -1;
        int prev = -1;
        int minDiff = 1440;

        for (int i = 0; i < 1440; i++) {
            if (!seen[i]) {
                continue;
            }
            if (first == -1) {
                first = i;
            } else {
                minDiff = Math.min(minDiff, i - prev);
            }
            prev = i;
        }

        // Check wrap-around difference across midnight (last -> first)
        minDiff = Math.min(minDiff, 1440 - prev + first);
        return minDiff;
    }
}