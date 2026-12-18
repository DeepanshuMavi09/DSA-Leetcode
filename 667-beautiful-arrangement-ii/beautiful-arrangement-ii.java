class Solution {
    public int[] constructArray(int n, int k) {
        int[] answer = new int[n];
        int low = 1;
        int high = n;
        int index = 0;

        // 1. Fill the first (n - k) elements sequentially
        // This guarantees a difference of 1 between adjacent elements
        for (int i = 0; i < n - k; i++) {
            answer[index++] = low++;
        }

        // 2. Alternate between high and low for the remaining k elements
        // This generates k - 1 new distinct differences (from k down to 2)
        boolean pickHigh = true;
        while (low <= high) {
            if (pickHigh) {
                answer[index++] = high--;
            } else {
                answer[index++] = low++;
            }
            pickHigh = !pickHigh;
        }

        return answer;
    }
}