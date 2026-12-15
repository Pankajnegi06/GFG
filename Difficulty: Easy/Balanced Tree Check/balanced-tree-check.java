/* Structure of binary tree node
class Node {
    int data;
    Node left, right;

    Node(int d)
    {
        data = d;
        left = right = null;
    }
}*/

class Solution {

    public int height(Node root) {
        if (root == null) return 0;

        int lh = height(root.left);
        if (lh == -1) return -1;  // Stop if left subtree is unbalanced

        int rh = height(root.right);
        if (rh == -1) return -1; // Stop if right subtree is unbalanced

        if (Math.abs(lh - rh) > 1) return -1;

        return 1 + Math.max(lh, rh);
    }

    public boolean isBalanced(Node root) {
        return height(root) != -1;
    }
}