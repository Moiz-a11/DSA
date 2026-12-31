// Day 11: Maximum Depth of Binary Tree
// Topic: Trees / DFS
//
// Problem: Given the root of a binary tree, return its maximum
// depth - the number of nodes along the longest path from the
// root down to the farthest leaf node.
//
// Example:      3
//              / \
//             9  20        -> depth 3  (3 -> 20 -> 15)
//                /  \
//               15   7
//          (empty tree)    -> depth 0
//          single node 1   -> depth 1
//
// Approach (recursive DFS):
// The depth of a tree is 1 plus the deeper of its two subtrees.
// An empty tree has depth 0, which is the base case that stops
// the recursion at the leaves. Each node asks its left and right
// children for their depths and returns the larger one plus
// itself. This visits every node exactly once.
//
// Time Complexity: O(n) - every node is visited exactly once.
// Space Complexity: O(h) - the recursion stack goes as deep as
// the tree height h; O(log n) for a balanced tree, O(n) worst
// case for a skewed (chain-like) tree.
public class MaximumDepthOfBinaryTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return 1 + Math.max(leftDepth, rightDepth);
    }

    public static void main(String[] args) {
        // 3 with left 9, right 20 (children 15 and 7) -> 3
        TreeNode tree1 = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(maxDepth(tree1)); // 3

        // Empty tree -> 0
        System.out.println(maxDepth(null)); // 0

        // Single node -> 1
        System.out.println(maxDepth(new TreeNode(1))); // 1

        // Skewed chain 1 -> 2 -> 3 -> 4 (right children only) -> 4
        TreeNode chain = new TreeNode(1, null,
                new TreeNode(2, null,
                        new TreeNode(3, null, new TreeNode(4))));
        System.out.println(maxDepth(chain)); // 4
    }
}
