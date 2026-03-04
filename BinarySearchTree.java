class BSTNode {
    int data;
    BSTNode left, right;

    BSTNode(int data) {
        this.data = data;
    }
}

public class BinarySearchTree {

    static BSTNode insert(BSTNode root, int key) {
        if (root == null) return new BSTNode(key);

        if (key < root.data)
            root.left = insert(root.left, key);
        else
            root.right = insert(root.right, key);

        return root;
    }

    static BSTNode delete(BSTNode root, int key) {
        if (root == null) return null;

        if (key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            root.data = minValue(root.right);
            root.right = delete(root.right, root.data);
        }
        return root;
    }

    static int minValue(BSTNode root) {
        while (root.left != null)
            root = root.left;
        return root.data;
    }

    static void inOrder(BSTNode root) {
        if (root != null) {
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }
    }

    public static void main(String[] args) {

        BSTNode root = null;
        int[] values = {2, 3, 8, 4, 6, 7, 10};

        for (int val : values)
            root = insert(root, val);

        root = insert(root, 9);   // Insert 9
        root = delete(root, 8);   // Remove 8

        System.out.print("InOrder after operations: ");
        inOrder(root);
    }
}