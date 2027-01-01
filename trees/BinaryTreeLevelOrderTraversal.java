// Day 12: Binary Tree Level Order Traversal
// Topic: Trees / BFS
//
// Problem: Given the root of a binary tree, return the level
// order traversal of its nodes' values - from left to right,
// level by level.
//
// Example:      3
//              / \
//             9  20        -> [[3], [9, 20], [15, 7]]
//                /  \
//               15   7
//          (empty tree)    -> []
//          single node 1   -> [[1]]
//
// Approach (BFS with a queue):
// Push the root into a queue. While the queue is not empty,
// snapshot its current size - that many nodes belong to the
// current level. Poll each of them, add its value to this
// level's list, and offer its left then right child (if any)
// for the next level. Snapshotting the size is the key trick:
// it keeps levels separate even though children are being
// added to the same queue.
//
// Time Complexity: O(n) - every node is queued and polled once.
// Space Complexity: O(n) - the queue can hold up to one full
// level, which is about n/2 nodes in a complete tree.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeLevelOrderTraversal {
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

    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            result.add(level);
        }
        return result;
    }

    public static void main(String[] args) {
        // 3 with left 9, right 20 (children 15 and 7)
        TreeNode tree1 = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(levelOrder(tree1)); // [[3], [9, 20], [15, 7]]

        // Empty tree -> []
        System.out.println(levelOrder(null)); // []

        // Single node -> [[1]]
        System.out.println(levelOrder(new TreeNode(1))); // [[1]]
    }
}
