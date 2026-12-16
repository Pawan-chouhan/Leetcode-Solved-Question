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
    int ans = 0;
        public int diameterOfBinaryTree(TreeNode root) {
        
        getdiamter(root);
        return ans;
    }
    public int getdiamter(TreeNode root){
        if(root==null)return 0;
        int L= getdiamter(root.left);
                int R= getdiamter(root.right);
                ans = Math.max(ans,(L+R));
                return Math.max(L,R)+1;

    }
}