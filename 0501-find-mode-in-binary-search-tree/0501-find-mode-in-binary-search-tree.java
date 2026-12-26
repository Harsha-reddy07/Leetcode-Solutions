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
    int count = 0;
    int maxCount = 0;
    int prev = Integer.MIN_VALUE;
    ArrayList<Integer> result = new ArrayList<>();
    public int[] findMode(TreeNode root) {
        inorder(root);
        int[] mode = new int[result.size()];
        for(int i=0 ; i<result.size() ; i++){
            mode[i] = result.get(i);
        }
        return mode;
    }
    void inorder(TreeNode root){
        if(root == null) return ;
        inorder(root.left);
        if(count == 0 || prev != root.val){
            count = 1;
        }
        else{
            count++;
        }
        if(count > maxCount){
            maxCount = count;
            result.clear();
            result.add(root.val);
        }
        else if(count == maxCount){
            result.add(root.val);
        }
        prev = root.val;
        inorder(root.right);
    }
}