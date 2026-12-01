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
    
    public int sumNumbers(TreeNode root) {
        int currNum = 0;
        return helper(root, 0);
    }

    int helper(TreeNode root, int currNum){
        if(root == null) return 0;
        int totalSum = 0;
        currNum = currNum * 10 + root.val;
        if(root.left == null && root.right == null){
            totalSum += currNum;
        }
        totalSum += helper(root.left, currNum);
        totalSum += helper(root.right, currNum);
        return totalSum;
    }
}