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
    class pair{
        TreeNode node;
        int level;
        pair(TreeNode node , int level){
            this.node = node;
            this.level = level;
        }
    }
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
   
        List<List<Integer>> ans = new ArrayList<>();
             if(root==null) return ans;
        List<Integer> arr = new ArrayList<>();
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(root , 0));
       while(q.size()>0){
        pair front = q.remove();
        TreeNode node = front.node;
        int level = front.level;
        if(node.left!=null){
            q.add(new pair(node.left , level+1));
        }
        if(node.right!=null){
            q.add(new pair(node.right , level+1));
        }
        arr.add(node.val);
         if(q.size()>=1){
         pair check = q.peek();
         int l = check.level;
         if(level!=l){
            ans.add(arr);
            arr = new ArrayList<>() ;
         }
        }
      

       }
       ans.add(arr);
       Collections.reverse(ans);
       return ans;
        
    }
}