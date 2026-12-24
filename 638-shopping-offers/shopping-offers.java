class Solution {
    public int shoppingOffers(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        Map<List<Integer>, Integer> memo = new HashMap<>();
        return dfs(price, special, needs, memo);
    }

    private int dfs(List<Integer> price, List<List<Integer>> special, List<Integer> needs, Map<List<Integer>, Integer> memo) {
        if (memo.containsKey(needs)) {
            return memo.get(needs);
        }

        int n = price.size();
        // Baseline: buy all remaining items without special offers
        int minCost = 0;
        for (int i = 0; i < n; i++) {
            minCost += needs.get(i) * price.get(i);
        }

        // Try each special offer if it doesn't exceed any need
        for (List<Integer> offer : special) {
            List<Integer> nextNeeds = new ArrayList<>(n);
            boolean valid = true;

            for (int i = 0; i < n; i++) {
                int rem = needs.get(i) - offer.get(i);
                if (rem < 0) {
                    valid = false;
                    break;
                }
                nextNeeds.add(rem);
            }

            if (valid) {
                int offerPrice = offer.get(n);
                minCost = Math.min(minCost, offerPrice + dfs(price, special, nextNeeds, memo));
            }
        }

        memo.put(needs, minCost);
        return minCost;
    }
}