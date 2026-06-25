package pbl.docutrack.modules.Tree_index_module;

import java.util.ArrayList;
import java.util.List;

public class AvlTree<T> {
    private Node<T> root;

    public void insert(int key, T value) {
        root = insert(root, key, value);
    }

    public List<T> inOrder() {
        List<T> values = new ArrayList<>();
        inOrder(root, values);
        return values;
    }

    public int height() {
        return height(root);
    }

    private Node<T> insert(Node<T> node, int key, T value) {
        if (node == null) {
            return new Node<>(key, value);
        }
        if (key < node.key) {
            node.left = insert(node.left, key, value);
        } else if (key > node.key) {
            node.right = insert(node.right, key, value);
        } else {
            node.value = value;
            return node;
        }
        updateHeight(node);
        return rebalance(node);
    }

    private Node<T> rebalance(Node<T> node) {
        int balance = height(node.left) - height(node.right);
        if (balance > 1) {
            if (height(node.left.left) < height(node.left.right)) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }
        if (balance < -1) {
            if (height(node.right.right) < height(node.right.left)) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }
        return node;
    }

    private Node<T> rotateRight(Node<T> node) {
        Node<T> left = node.left;
        node.left = left.right;
        left.right = node;
        updateHeight(node);
        updateHeight(left);
        return left;
    }

    private Node<T> rotateLeft(Node<T> node) {
        Node<T> right = node.right;
        node.right = right.left;
        right.left = node;
        updateHeight(node);
        updateHeight(right);
        return right;
    }

    private void updateHeight(Node<T> node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    private int height(Node<T> node) {
        return node == null ? 0 : node.height;
    }

    private void inOrder(Node<T> node, List<T> values) {
        if (node == null) {
            return;
        }
        inOrder(node.left, values);
        values.add(node.value);
        inOrder(node.right, values);
    }

    private static final class Node<T> {
        private final int key;
        private T value;
        private int height = 1;
        private Node<T> left;
        private Node<T> right;

        private Node(int key, T value) {
            this.key = key;
            this.value = value;
        }
    }
}
