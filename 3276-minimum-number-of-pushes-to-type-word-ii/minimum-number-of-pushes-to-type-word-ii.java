class Solution {
    public int minimumPushes(String word) {
        int[] freq = new int[26];
        for (int i = 0; i < word.length(); i++) {
            freq[word.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int pushes = 0;
        int distinct = 0;
        for (int i = 25; i >= 0 && freq[i] > 0; i--) {
            pushes += freq[i] * ((distinct / 8) + 1);
            distinct++;
        }
        return pushes;
    }
}