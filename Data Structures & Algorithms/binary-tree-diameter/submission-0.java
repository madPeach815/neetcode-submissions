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
    int maxD = 0;

    public int diameterOfBinaryTree(TreeNode root) {      
        height(root);
        return maxD;
        }  
    

    public int height(TreeNode root) {
        int h = 0; 

        if (root != null) {
            int leftH = height(root.left);
            int rightH = height(root.right);

            if (leftH + rightH > maxD) {
                maxD = leftH + rightH;
            }

            h = 1 + (leftH > rightH ? leftH : rightH);
        }

        return h;
    }
}
