class BTNode {
    int data;
    BTNode left, right;

    BTNode(int data) {
        this.data = data;
    }
}

public class BinaryTreeTraversal {

    public static void main(String[] args) {

        BTNode root = new BTNode(2);
        root.left = new BTNode(3);
        root.right = new BTNode(5);
        root.left.left = new BTNode(4);
        root.left.right = new BTNode(6);
        root.right.left = new BTNode(7);
        root.right.right = new BTNode(8);

        System.out.print("InOrder: ");
        inOrder(root);

        System.out.print("\nPreOrder: ");
        preOrder(root);
    }

    static void inOrder(BTNode node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.data + " ");
            inOrder(node.right);
        }
    }

    static void preOrder(BTNode node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }
} 
