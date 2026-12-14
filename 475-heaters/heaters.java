import java.util.Arrays;

class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);
        int maxRadius = 0;

        for (int house : houses) {
            int index = Arrays.binarySearch(heaters, house);

            // If exact match is found, distance to nearest heater is 0
            if (index >= 0) {
                continue;
            }

            // Convert negative insertion point: -(insertionPoint) - 1
            int insertPos = -(index + 1);

            int distLeft = (insertPos - 1 >= 0) ? house - heaters[insertPos - 1] : Integer.MAX_VALUE;
            int distRight = (insertPos < heaters.length) ? heaters[insertPos] - house : Integer.MAX_VALUE;

            int minDist = Math.min(distLeft, distRight);
            maxRadius = Math.max(maxRadius, minDist);
        }

        return maxRadius;
    }
}