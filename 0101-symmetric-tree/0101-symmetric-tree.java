
class Solution {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;

        return solve(root.left, root.right);
    }

    public boolean solve(TreeNode p, TreeNode q) {

        if (p == null && q == null) return true;

        if (p == null || q == null) return false;

        if (p.val != q.val) return false;

        boolean outer = solve(p.left, q.right);

        boolean inner = solve(p.right, q.left);

        return outer && inner;
    }
}
