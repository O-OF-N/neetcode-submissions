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
    public record Status(boolean foundP, boolean foundQ, TreeNode ancestor){};
    public Status find(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null) {
            return new Status(false, false, null);
        }
        Status leftStatus = find(root.left, p, q);
        Status rightStatus = find(root.right, p, q);
        boolean foundP = root.val==p.val | leftStatus.foundP | rightStatus.foundP;
        boolean foundQ = root.val==q.val | leftStatus.foundQ | rightStatus.foundQ;
        TreeNode ancestor = null;
        if(leftStatus.ancestor!=null) {
            return new Status(foundP, foundQ, leftStatus.ancestor);
        }
        if(rightStatus.ancestor!=null) {
            return new Status(foundP, foundQ, rightStatus.ancestor);
        }
        if(foundP && foundQ) {
            return new Status(foundP, foundQ, root);
        }
        return new Status(foundP, foundQ, null);

    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Status s = find(root, p, q);
        return s.ancestor;
    }
}
