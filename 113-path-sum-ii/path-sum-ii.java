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
    public void pathsum2(TreeNode root , List<Integer> arr ,List<List<Integer>> ans  , int targetSum , int sum){
        if(root==null) return ;
        sum = sum+root.val;
        arr.add(root.val);
        if(root.left==null && root.right==null && targetSum==sum){
            ArrayList<Integer> list = new ArrayList<>();
            list.addAll(arr);    
            ans.add(list);
        }
        pathsum2(root.left , arr , ans , targetSum , sum);
        pathsum2(root.right , arr , ans , targetSum , sum);
        arr.remove(arr.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        pathsum2(root, arr , ans , targetSum , 0);
        return ans;
    }
}