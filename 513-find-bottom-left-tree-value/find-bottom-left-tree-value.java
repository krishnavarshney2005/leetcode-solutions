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
     private void view (TreeNode root , int level , ArrayList<Integer> ans){
        if(root==null) return ;
        if(level==ans.size()){
             ans.add(root.val);
             ans.set(0 , root.val);
        }
        view(root.left , level+1 , ans);
        view(root.right , level+1 , ans);
    }
    public int findBottomLeftValue(TreeNode root) {
          ArrayList<Integer> ans  =new ArrayList<>();
             view(root , 0 , ans);
             return ans.get(0);
    }
}