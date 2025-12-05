package h2;

import java.util.Arrays;

public class H2_main {

    public static void main(String[] args) {
        int[] res1 = change(new int[]{2, 7, 1, 9}, new int[]{5, 6, 7}, 2, 4);
        int[] res2 = change(new int[]{2, 7, 1, 9}, new int[]{2, 7, 1, 9}, 2, 4);
    }

    public static int[] change(int[] a, int[] b, int start, int end) {
        if (end <= start) {
            return new int[0];
        }

        boolean identisch = Arrays.compare(a, b) == 0;

        if (!identisch) {
            return Arrays.copyOf(a, a.length);
        } else {
            Arrays.sort(a);
            return Arrays.copyOfRange(a, start, end);
        }
    }
}