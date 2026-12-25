class Solution {
    public String customSortString(String order, String s) {
        int[] freq = new int[26];
        
        // 1. Count character frequencies in s
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        StringBuilder result = new StringBuilder();
        
        // 2. Append characters in the exact sequence of 'order'
        for (char c : order.toCharArray()) {
            while (freq[c - 'a'] > 0) {
                result.append(c);
                freq[c - 'a']--;
            }
        }
        
        // 3. Append any remaining characters not in 'order'
        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0) {
                result.append((char) (i + 'a'));
                freq[i]--;
            }
        }
        
        return result.toString();
    }
}