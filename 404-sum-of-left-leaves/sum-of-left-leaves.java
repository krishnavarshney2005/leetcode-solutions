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
    private void sums (TreeNode root, ArrayList<Integer> arr){
        if(root ==null) return ;
           if(root.left != null && root.left.left == null 
           && root.left.right == null) {
            arr.add(root.left.val);
        }
         sums(root.left , arr);
        sums(root.right , arr);
    }
    public int sumOfLeftLeaves(TreeNode root) {
        if(root.left==null && root.right==null) return 0;
        ArrayList<Integer> arr = new ArrayList<>();
        sums(root , arr);
        int s  = 0;
        for(int i = 0;i<arr.size();i++){
                s = s+arr.get(i);
        }
        return s;
    }
}