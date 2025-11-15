package HashTables;

public class BinaryTreeExample {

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

        // Insert nodes manually based on the diagram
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

        // Size method to count number of nodes
        int size(Node node) {
            if (node == null)
                return 0;
            return 1 + size(node.left) + size(node.right);
        }

        int size() {
            return size(root);
        }

        // Optional: Inorder traversal to verify structure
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
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        System.out.println("Inorder traversal of tree:");
        tree.inorder();
        System.out.println("\nTotal number of nodes (size): " + tree.size());
    }
}

