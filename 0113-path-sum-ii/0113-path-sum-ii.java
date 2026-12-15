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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
         List<List<Integer>>ans = new ArrayList<>();
          List<Integer>curr= new ArrayList<>();
         solve(ans,curr,root,targetSum);
         return ans;
    }
public void solve( List<List<Integer>>ans,List<Integer>curr,TreeNode root, int targetSum){
    if(root==null)return ;
    curr.add(root.val);
    if(root.left==null&&root.right==null&&targetSum==root.val){
        ans.add(new ArrayList<>(curr));
    }
    solve(ans,curr,root.left,targetSum-root.val);
    solve(ans,curr,root.right,targetSum-root.val);
    curr.remove(curr.size()-1);


}
}