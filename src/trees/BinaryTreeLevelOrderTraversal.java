package trees;

import common.TreeNode;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * 102. Binary Tree Level Order Traversal (Iterative BFS)
 */
public class BinaryTreeLevelOrderTraversal {

    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }
        Queue<TreeNode> visitedNode = new LinkedList<>();
        visitedNode.add(root);
        List<List<Integer>> result = new ArrayList<>();
        while (!visitedNode.isEmpty()) {
            List<Integer> subList = new ArrayList<>();
            int length = visitedNode.size();
            for (int i = 0; i < length; i++) {
                TreeNode node = visitedNode.remove();
                if (node != null) {
                    subList.add(node.val);
                    if (node.left != null) visitedNode.add(node.left);
                    if (node.right != null) visitedNode.add(node.right);
                }
            }
            result.add(subList);
        }
        return result;
    }
}
