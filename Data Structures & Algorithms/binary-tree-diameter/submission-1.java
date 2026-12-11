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
    public record Diameter(int depth, int maxDiameter){};
    public Diameter findMaxDiameter(TreeNode root) {
        if(root == null) {
            return new Diameter(0,0);
        }
        Diameter left = findMaxDiameter(root.left);
        Diameter right = findMaxDiameter(root.right);
        System.out.println("root = " + root.val + " left = " + left + " right= " + right);
        int depth = Math.max(left.depth, right.depth) + 1;
        int leftDiameter = left.maxDiameter;
        int rightDiameter = right.maxDiameter;
        int diameter = left.depth+right.depth;
        int maxDiameter = Math.max(Math.max(leftDiameter,rightDiameter), diameter);
        return new Diameter(depth, maxDiameter);
        
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null) {
            return 0;
        }
        Diameter diameter = findMaxDiameter(root);
        return diameter.maxDiameter;
        
    }
}
