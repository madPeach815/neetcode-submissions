/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

// need to find depth of left and right from each node first.
class Solution {
    public boolean isBalanced(TreeNode root) {
        boolean result = false;

        if (root == null) {
            result = true;
        } else {
        int deff = Math.abs(height(root.left) - height(root.right));
            if (deff <= 1 && isBalanced(root.left) && isBalanced(root.right)) {
                result = true;
            }
        }
        return result;
    }

    public int height(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int hLeft = height(root.left);
        int hRight = height(root.right);

        return 1 + (hLeft > hRight ? hLeft : hRight);
    }
}
