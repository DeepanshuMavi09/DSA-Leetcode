/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;
    ...
};
*/

class Solution {
    public Node construct(int[][] grid) {
        return build(grid, 0, 0, grid.length);
    }

    private Node build(int[][] grid, int r, int c, int len) {
        // Base case: single cell is always a leaf
        if (len == 1) {
            return new Node(grid[r][c] == 1, true);
        }

        int half = len / 2;
        Node topLeft = build(grid, r, c, half);
        Node topRight = build(grid, r, c + half, half);
        Node bottomLeft = build(grid, r + half, c, half);
        Node bottomRight = build(grid, r + half, c + half, half);

        // Merge if all 4 quadrants are leaves with the same value
        if (topLeft.isLeaf && topRight.isLeaf && bottomLeft.isLeaf && bottomRight.isLeaf
                && topLeft.val == topRight.val 
                && topRight.val == bottomLeft.val 
                && bottomLeft.val == bottomRight.val) {
            return new Node(topLeft.val, true);
        }

        // Otherwise, create an internal node (val can be true or false)
        return new Node(true, false, topLeft, topRight, bottomLeft, bottomRight);
    }
}