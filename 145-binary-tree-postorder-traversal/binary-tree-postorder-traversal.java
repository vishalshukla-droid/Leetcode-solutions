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
    public List<Integer> postorderTraversal(TreeNode root) {
        
        List<Integer> ret = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
      if(root!=null)  st.push(root);
        while(!st.isEmpty()){
            TreeNode top =st.pop();
            ret.add(top.val);
          
           if(top.left!=null) st.push(top.left);
             if(top.right!=null) st.push(top.right);
        }
        Collections.reverse(ret);
       
return ret;

    }
}