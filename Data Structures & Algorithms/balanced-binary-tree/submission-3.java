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
       return height(root) != -1;
    }

    public int height(TreeNode root) {
        int result = 0;
        if (root != null) {
        int left = height(root.left);
        int right = height(root.right);

        if (left == -1 || right == -1 || left - right > 1 || right - left > 1) {
            result = -1;
        } else {
            result = 1 + (left > right ? left : right);
        }   
    }    
    return result;    
}
}