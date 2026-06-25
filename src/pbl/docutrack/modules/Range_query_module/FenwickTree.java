package pbl.docutrack.modules.Range_query_module;

public class FenwickTree {
    private final int size;
    private final int[] tree;

    public FenwickTree(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Fenwick tree size must be positive");
        }
        this.size = size;
        tree = new int[size + 1];
    }

    public FenwickTree(int[] values) {
        this(values.length);
        for (int i = 0; i < values.length; i++) {
            tree[i + 1] = values[i];
        }
        for (int i = 1; i <= size; i++) {
            int parent = i + (i & -i);
            if (parent <= size) {
                tree[parent] += tree[i];
            }
        }
    }

    public void add(int index, int value) {
        checkIndex(index);
        for (int i = index + 1; i < tree.length; i += i & -i) {
            tree[i] += value;
        }
    }

    public int rangeSum(int left, int right) {
        if (right < left) {
            return 0;
        }
        checkIndex(left);
        checkIndex(right);
        return prefixSum(right) - (left == 0 ? 0 : prefixSum(left - 1));
    }

    private int prefixSum(int index) {
        int sum = 0;
        for (int i = index + 1; i > 0; i -= i & -i) {
            sum += tree[i];
        }
        return sum;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }
    }
}
