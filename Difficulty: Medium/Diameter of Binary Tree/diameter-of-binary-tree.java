/*Structure of binary tree Node
class Node {
    int data;
    Node left;
    Node right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
};*/

class Solution {
    int max;
    public  int height(Node root) {
        if (root == null) return 0;
        return Math.max(height(root.left), height(root.right)) + 1;
    }   
    public int diameter(Node root) {
        if(root == null) return 0;
        max = Math.max(height(root.left) + height(root.right),max);
        diameter(root.left);
        diameter(root.right);
        return max;
    }
}