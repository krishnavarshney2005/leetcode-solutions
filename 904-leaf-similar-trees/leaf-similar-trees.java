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
    private void leaf(TreeNode root , ArrayList<Integer> list){
        if(root ==null) return ;
        if(root.left ==null && root.right ==null) {
            list.add(root.val);
        }
        leaf(root.left , list);
        leaf(root.right , list);
    }
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        leaf(root1 , list1);
        leaf(root2 , list2);
        boolean flag = true;
        if(list1.size()==list2.size()){
            for(int i = 0;i<list1.size();i++){
                if(!list1.get(i).equals(list2.get(i))){
                     flag = false;
                         break;
                    }
            }
            return flag;
        }
        else return false;
        
    }
}