import java.util.*;

class Solution {
    public String[] findWords(String[] words) {
        // Row mapping for 'a' to 'z':
        // Row 1: qwertyuiop, Row 2: asdfghjkl, Row 3: zxcvbnm
        int[] rows = {
            2, 3, 3, 2, 1, 2, 2, 2, 1, 2, 2, 2, 3, // a - m
            3, 1, 1, 1, 1, 2, 1, 1, 3, 1, 3, 1, 3  // n - z
        };

        List<String> validWords = new ArrayList<>();

        for (String word : words) {
            int targetRow = rows[Character.toLowerCase(word.charAt(0)) - 'a'];
            boolean isValid = true;

            for (int i = 1; i < word.length(); i++) {
                if (rows[Character.toLowerCase(word.charAt(i)) - 'a'] != targetRow) {
                    isValid = false;
                    break;
                }
            }

            if (isValid) {
                validWords.add(word);
            }
        }

        return validWords.toArray(new String[0]);
    }
}