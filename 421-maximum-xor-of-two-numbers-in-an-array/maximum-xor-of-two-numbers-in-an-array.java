class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    public int findMaximumXOR(int[] nums) {
        if (nums == null || nums.length < 2) {
            return 0;
        }

        TrieNode root = new TrieNode();
        int maxXor = 0;

        // Build the binary Trie over bits 30 down to 0
        for (int num : nums) {
            TrieNode curr = root;
            for (int b = 30; b >= 0; b--) {
                int bit = (num >>> b) & 1;
                if (curr.children[bit] == null) {
                    curr.children[bit] = new TrieNode();
                }
                curr = curr.children[bit];
            }
        }

        // Greedily maximize XOR for each number
        for (int num : nums) {
            TrieNode curr = root;
            int currentXor = 0;

            for (int b = 30; b >= 0; b--) {
                int bit = (num >>> b) & 1;
                int oppositeBit = bit ^ 1;

                if (curr.children[oppositeBit] != null) {
                    currentXor |= (1 << b);
                    curr = curr.children[oppositeBit];
                } else {
                    curr = curr.children[bit];
                }
            }

            if (currentXor > maxXor) {
                maxXor = currentXor;
            }
        }

        return maxXor;
    }
}