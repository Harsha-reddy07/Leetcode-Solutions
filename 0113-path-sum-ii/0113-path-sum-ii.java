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

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> finalList = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        helper(root, targetSum, list, finalList);
        return finalList;
    }

    void helper(TreeNode root, int targetSum,  List<Integer> list, List<List<Integer>> finalList){
        if(root == null) return ;

        targetSum -= root.val;
        list.add(root.val);

        if(root.left == null && root.right == null){
            if(targetSum == 0){
                finalList.add(new ArrayList<>(list));
            }
        }

        helper(root.left, targetSum, list, finalList);
        helper(root.right , targetSum, list, finalList);
        list.remove(list.size() - 1);
    }
}