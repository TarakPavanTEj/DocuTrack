package pbl.docutrack.modules.Tree_index_module;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree<T> {
    private Node<T> root;

    public void insert(int key, T value) {
        root = insert(root, key, value);
    }

    public boolean contains(int key) {
        Node<T> current = root;
        while (current != null) {
            if (key == current.key) {
                return true;
            }
            current = key < current.key ? current.left : current.right;
        }
        return false;
    }

    public void delete(int key) {
        root = delete(root, key);
    }

    public List<T> inOrder() {
        List<T> values = new ArrayList<>();
        inOrder(root, values);
        return values;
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
        }
        return node;
    }

    private Node<T> delete(Node<T> node, int key) {
        if (node == null) {
            return null;
        }
        if (key < node.key) {
            node.left = delete(node.left, key);
        } else if (key > node.key) {
            node.right = delete(node.right, key);
        } else if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        } else {
            Node<T> successor = min(node.right);
            node.key = successor.key;
            node.value = successor.value;
            node.right = delete(node.right, successor.key);
        }
        return node;
    }

    private Node<T> min(Node<T> node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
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
        private int key;
        private T value;
        private Node<T> left;
        private Node<T> right;

        private Node(int key, T value) {
            this.key = key;
            this.value = value;
        }
    }
}
