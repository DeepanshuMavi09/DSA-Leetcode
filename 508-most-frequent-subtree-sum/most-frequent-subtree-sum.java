import java.util.*;

class Solution {
    private int maxFreq = 0;

    public int[] findFrequentTreeSum(TreeNode root) {
        if (root == null) {
            return new int[0];
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        computeSubtreeSum(root, freqMap);

        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() == maxFreq) {
                result.add(entry.getKey());
            }
        }

        int[] ans = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }

    private int computeSubtreeSum(TreeNode node, Map<Integer, Integer> freqMap) {
        if (node == null) {
            return 0;
        }

        int leftSum = computeSubtreeSum(node.left, freqMap);
        int rightSum = computeSubtreeSum(node.right, freqMap);
        int sum = node.val + leftSum + rightSum;

        int updatedFreq = freqMap.getOrDefault(sum, 0) + 1;
        freqMap.put(sum, updatedFreq);
        maxFreq = Math.max(maxFreq, updatedFreq);

        return sum;
    }
}