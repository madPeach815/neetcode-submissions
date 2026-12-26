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

class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        boolean result = false;
        if (root != null) {
            if (subRoot != null) {
                if (root.val == subRoot.val) {
                    result = isSameTree(root, subRoot) || isSubtree(root.left, subRoot)
                        || isSubtree(root.right, subRoot);
                } else {
                    result = isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
                }
            }
        }
        return result;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        boolean result = false;
        if (p != null && q != null && p.val == q.val) {
            result = isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
        }
        if (p == null && q == null) {
            result = true;
        }

        return result;
    }
}
