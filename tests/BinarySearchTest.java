import java.util.Arrays;

public final class BinarySearchTest {
    private static int checked;
    private static int arrays;

    private static void check(int[] a, int key) {
        int[] before = a.clone();
        boolean present = false;
        for (int value : before) if (value == key) present = true;
        int index = BinarySearch.search(a, key);
        boolean valid = present
                ? index >= 0 && index < before.length && before[index] == key
                : index == -1;
        if (!valid || !Arrays.equals(before, a)) {
            throw new AssertionError(Arrays.toString(before) + ", key=" + key + ", index=" + index);
        }
        checked++;
    }

    private static void enumerate(int[] a, int i, int min) {
        if (i == a.length) {
            arrays++;
            for (int k = -3; k <= 3; k++) check(a, k);
            return;
        }
        for (int v = min; v <= 2; v++) {
            a[i] = v;
            enumerate(a, i + 1, v);
        }
    }

    public static void main(String[] args) {
        for (int n = 0; n <= 8; n++) enumerate(new int[n], 0, -2);
        System.out.printf("Arrays: %d, exhaustive checks: %d%n", arrays, checked);
        int[] extremes = {Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE};
        for (int key : new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE + 1, -1, 0,
                                 Integer.MAX_VALUE - 1, Integer.MAX_VALUE}) check(extremes, key);
        int[] large = new int[1_000_001];
        Arrays.setAll(large, i -> i * 2);
        for (int key : new int[]{-1, 0, 1, 1000000, 1999999, 2000000, 2000001}) check(large, key);
        System.out.println("PASS: " + checked);
    }
}
