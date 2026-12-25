import java.util.*;

class Solution {
    // Lightweight wrapper to avoid creating substring copies
    static class Node {
        String word;
        int index;
        Node(String word, int index) {
            this.word = word;
            this.index = index;
        }
    }

    public int numMatchingSubseq(String s, String[] words) {
        List<Node>[] buckets = new ArrayList[26];
        for (int i = 0; i < 26; i++) {
            buckets[i] = new ArrayList<>();
        }

        // 1. Put each word into the bucket of its first character
        for (String w : words) {
            buckets[w.charAt(0) - 'a'].add(new Node(w, 0));
        }

        int count = 0;

        // 2. Scan s once
        for (char c : s.toCharArray()) {
            List<Node> currentBucket = buckets[c - 'a'];
            // Reset the bucket before processing so words needing 'c' again can be re-added
            buckets[c - 'a'] = new ArrayList<>();

            for (Node node : currentBucket) {
                node.index++;
                if (node.index == node.word.length()) {
                    count++;
                } else {
                    char nextChar = node.word.charAt(node.index);
                    buckets[nextChar - 'a'].add(node);
                }
            }
        }

        return count;
    }
}