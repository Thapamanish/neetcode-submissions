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
    int count = 0;
    public int goodNodes(TreeNode root) {
        findGoodNodes(root, Integer.MIN_VALUE);
        return count;
    }

    public void findGoodNodes(TreeNode root, int maxVal){
        if(root == null) return;

        if(root.val >= maxVal) count++;

        findGoodNodes(root.left, Math.max(maxVal, root.val));
        findGoodNodes(root.right, Math.max(maxVal, root.val));
    }
}
