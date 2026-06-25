package pbl.docutrack.modules.Range_query_module;

public class SegmentTree {
    private final int size;
    private final int[] tree;

    public SegmentTree(int[] values) {
        int n = 1;
        while (n < values.length) {
            n <<= 1;
        }
        size = n;
        tree = new int[size * 2];
        System.arraycopy(values, 0, tree, size, values.length);
        for (int i = size - 1; i > 0; i--) {
            tree[i] = tree[i * 2] + tree[i * 2 + 1];
        }
    }

    public int rangeSum(int left, int right) {
        int sum = 0;
        left += size;
        right += size;
        while (left <= right) {
            if ((left & 1) == 1) {
                sum += tree[left++];
            }
            if ((right & 1) == 0) {
                sum += tree[right--];
            }
            left >>= 1;
            right >>= 1;
        }
        return sum;
    }
}
