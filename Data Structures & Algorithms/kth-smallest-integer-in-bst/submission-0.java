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
    int remaining;
    public int kthSmallest(TreeNode root, int k) {
        remaining = k;
        return findKSmallest(root).val;

    }

    public TreeNode findKSmallest(TreeNode root){
        if(root == null) return root;

        TreeNode left = findKSmallest(root.left);
        if(left != null) return left;
        remaining--;
        if(remaining == 0) return root;
        return findKSmallest(root.right);
    }
}
