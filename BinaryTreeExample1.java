package HashTables;

public class BinaryTreeExample1 {

    // Node class for the binary tree
    static class Node {
        int key;
        Node left, right;

        Node(int item) {
            key = item;
            left = right = null;
        }
    }

    // BinaryTree class
    static class BinaryTree {
        Node root;

        // Manually build the tree structure shown in the image
        public BinaryTree() {
            root = new Node(56);              // Root

            root.left = new Node(30);
            root.right = new Node(70);

            root.left.left = new Node(22);
            root.left.right = new Node(40);

            root.right.left = new Node(60);
            root.right.right = new Node(95);

            root.left.left.left = new Node(11);
            root.left.left.left.left = new Node(3);
            root.left.left.left.right = new Node(16);

            root.right.left.left = new Node(63);
            root.right.left.right = new Node(65);

            root.right.right.right = new Node(67);
        }

        // Calculate the size (total number of nodes) of the tree
        int size(Node node) {
            if (node == null)
                return 0;
            return 1 + size(node.left) + size(node.right);
        }

        int size() {
            return size(root);
        }

        // Inorder traversal (left, root, right)
        void inorder(Node node) {
            if (node == null)
                return;
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }

        void inorder() {
            inorder(root);
        }

        // Recursive search method
        boolean search(Node node, int key) {
            if (node == null)
                return false;
            if (node.key == key)
                return true;
            return search(node.left, key) || search(node.right, key);
        }

        boolean search(int key) {
            return search(root, key);
        }
    }

    // Main method
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        System.out.println("Inorder traversal of the tree:");
        tree.inorder();

        System.out.println("\n\nTotal number of nodes (size): " + tree.size());

        // Search for key 63
        int keyToSearch = 63;
        System.out.println("\nSearching for key " + keyToSearch + ": " +
                (tree.search(keyToSearch) ? "Found ✅" : "Not Found ❌"));
    }
}

