package BinaryTree;

public class Transform_Sum_Tree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static int transform(Node root) {
        if (root == null) {
            return 0;
        }

        int leftSum = transform(root.left);
        int rightSum = transform(root.right);

        int oldVal = root.data;
        int newVal = leftSum + rightSum;

        root.data = newVal;

        return oldVal + newVal;
    }

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String args[]) {
        /*
         * 10
         * / \
         * 5 2
         * / \
         * 3 1
         */
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(2);
        root.left.left = new Node(3);
        root.left.right = new Node(1);

        System.out.print("Before: ");
        preorder(root);
        System.out.println();

        transform(root);

        System.out.print("After: ");
        preorder(root);
        System.out.println();
    }
}