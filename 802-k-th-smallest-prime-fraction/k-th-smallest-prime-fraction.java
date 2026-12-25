class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        int n = arr.length;
        double low = 0.0;
        double high = 1.0;

        while (low < high) {
            double mid = (low + high) / 2.0;
            double maxFraction = 0.0;
            int total = 0;
            int num = 0, den = 1;
            int j = 1;

            for (int i = 0; i < n - 1; i++) {
                // Move j forward until arr[i] / arr[j] <= mid
                while (j < n && arr[i] > mid * arr[j]) {
                    j++;
                }
                // All denominators from j to n-1 are valid
                total += (n - j);

                if (j == n) break;

                // Track the largest fraction <= mid
                double current = (double) arr[i] / arr[j];
                if (current > maxFraction) {
                    maxFraction = current;
                    num = arr[i];
                    den = arr[j];
                }
            }

            if (total == k) {
                return new int[]{num, den};
            } else if (total > k) {
                high = mid;
            } else {
                low = mid;
            }
        }

        return new int[]{};
    }
}