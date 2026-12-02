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
    HashMap<Integer,Integer> map = new HashMap<>();
    int rootIndex;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        for(int i=0 ; i<inorder.length ; i++){
            map.put(inorder[i], i);
        }
        rootIndex = postorder.length - 1;
        return helper(inorder,postorder, 0, postorder.length-1);
    }

    TreeNode helper(int[] inorder,int[] postorder, int left, int right){
        if(left > right) return null;
        int rootVal = postorder[rootIndex--];
        int mid = map.get(rootVal);
        TreeNode root = new TreeNode(rootVal);
        root.right = helper(inorder,postorder, mid+1, right);
        root.left = helper(inorder,postorder, left, mid-1);
        return root;
    }
}