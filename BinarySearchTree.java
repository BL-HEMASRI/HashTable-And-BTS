package HashTables;

public class BinarySearchTree {
    static class MyBinaryNode<K extends Comparable<K>> {
        K key;
        MyBinaryNode<K> left;
        MyBinaryNode<K> right;

        public MyBinaryNode(K key) {
            this.key = key;
            this.left = null;
            this.right = null;
        }
    }

    static class BST<K extends Comparable<K>> {
        MyBinaryNode<K> root;

        public void add(K key) {
            root = addRecursively(root, key);
        }

        private MyBinaryNode<K> addRecursively(MyBinaryNode<K> current, K key) {
            if (current == null) {
                return new MyBinaryNode<>(key);
            }
            int compare = key.compareTo(current.key);
            if (compare < 0) {
                current.left = addRecursively(current.left, key);
            } else if (compare > 0) {
                current.right = addRecursively(current.right, key);
            }
            return current;
        }

        public void printInOrder() {
            printInOrderRecursively(root);
        }

        private void printInOrderRecursively(MyBinaryNode<K> current) {
            if (current != null) {
                printInOrderRecursively(current.left);
                System.out.print(current.key + " ");
                printInOrderRecursively(current.right);
            }
        }
    }

    public static void main(String[] args) {
        BST<Integer> bst = new BST<>();
        bst.add(56);
        bst.add(30);
        bst.add(70);
        System.out.println("In-order traversal of BST:");
        bst.printInOrder();
    }
}
