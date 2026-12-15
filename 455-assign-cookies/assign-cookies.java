import java.util.Arrays;

class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0; // pointer for children (greed factor)
        int j = 0; // pointer for cookies (cookie size)

        while (i < g.length && j < s.length) {
            if (s[j] >= g[i]) {
                i++; // child i is content
            }
            j++; // move to next cookie (either used or too small)
        }

        return i;
    }
}