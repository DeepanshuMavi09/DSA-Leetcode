class Solution {
    public String countAndSay(int n) {
        String current = "1";
        
        // Build the sequence from step 2 up to n
        for (int i = 1; i < n; i++) {
            StringBuilder next = new StringBuilder();
            int len = current.length();
            
            for (int j = 0; j < len; j++) {
                int count = 1;
                // Count consecutive identical characters
                while (j + 1 < len && current.charAt(j) == current.charAt(j + 1)) {
                    count++;
                    j++;
                }
                // Append the frequency followed by the digit
                next.append(count).append(current.charAt(j));
            }
            
            current = next.toString();
        }
        
        return current;
    }
}