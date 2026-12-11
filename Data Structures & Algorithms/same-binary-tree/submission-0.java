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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> tree1 = new LinkedList<>();
        Queue<TreeNode> tree2 = new LinkedList<>();
        if(p!=null) {
            tree1.offer(p);
        }
        if(q!=null) {
            tree2.offer(q);
        }
        int count = 0;
        while(!tree1.isEmpty() && !tree2.isEmpty()) {
            TreeNode t1 = tree1.poll();
            TreeNode t2 = tree2.poll();
            if(count++>10) {
                break;
            }
            System.out.println("t1 = " + t1.val +" t2 = " + t2.val);
            if(t1.val!=t2.val) {
                return false;
            }
            if(t1.left!=null) {
                tree1.offer(t1.left);
            } else if(t1.val>=-100){
                tree1.offer(new TreeNode(-200));
            }
            if(t1.right!=null) {
                tree1.offer(t1.right);
            } else if(t1.val>=-100){
                tree1.offer(new TreeNode(-200));
            }
            if(t2.left!=null) {
                tree2.offer(t2.left);
            } else if(t1.val>=-100){
                tree2.offer(new TreeNode(-200));
            }
            if(t2.right!=null) {
                tree2.offer(t2.right);
            } else if(t1.val>=-100){
                tree2.offer(new TreeNode(-200));
            }
        }
        return tree1.size()==0 && tree2.size()==0; 
    }
}
