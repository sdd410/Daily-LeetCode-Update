package trees;

import common.TreeNode;

/**
 * 543. Diameter of Binary Tree
 */
public class DiameterOfBinaryTree {

    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        if (root == null) {
            return 0;
        }
        depth(root);
        return diameter;
    }

    private int depth(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = depth(node.left);
        int right = depth(node.right);

        diameter = Math.max(diameter, left + right);
        return 1 + Math.max(left, right);
    }
}
