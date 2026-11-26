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
    public int maxDepth(TreeNode root) {

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        if(root == null){
            return 0;
        }
        int height = 0;
        int countAtLevel = 0;
        while(true){
             countAtLevel = queue.size();
            if(countAtLevel == 0){
                return height;
            }

            while(countAtLevel > 0){
                TreeNode node = queue.poll();
                if(node.left != null){
                    queue.add(node.left);
                }
                if(node.right != null){
                    queue.add(node.right);
                }
                countAtLevel--;
            }
            height++;

        }
        
    }
}
