package binarysearch;

public class CuttingWood {
    public static void main(String[] args) {
        int a[] = { 2, 6, 4, 8 };
        int k = 7;
        int result = cuttingWood(a, k);
        System.out.println(result);
    }

    private static int cuttingWood(int[] a, int k) {
        int left = 0;
        int right = max(a);
        while (left < right) {
            int mid = (left + right) / 2 + 1;
            if (function(a, k, mid)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    private static boolean function(int[] a, int k, int mid) {
        int count = 0;
        for (int i : a) {
            if (i > mid) {
                count = count + i - mid;
            }
        }
        return count >= k;
    }

    private static int max(int[] a) {
        int max = 0;
        for (int i : a) {
            max = Math.max(i, max);
        }
        return max;
    }
}
