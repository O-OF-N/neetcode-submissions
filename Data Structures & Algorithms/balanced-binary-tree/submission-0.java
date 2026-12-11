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
    public record TreeDetail(int depth,boolean isBalanced){};
    public TreeDetail check(TreeNode root) {
        if (root==null) {
            return new TreeDetail(0, true);
        }
        TreeDetail left = check(root.left);
        TreeDetail right = check(root.right);
        int diff = Math.abs(left.depth-right.depth);
        if(!left.isBalanced || !right.isBalanced ||diff>1) {
            return new TreeDetail(0, false);
        }
        int depth = Math.max(left.depth,right.depth);
        return new TreeDetail(depth+1, true);
    }
    public boolean isBalanced(TreeNode root) {
        TreeDetail result = check(root);
        return result.isBalanced;
    }
}
