package binarysearch;

public class TargetLookup {
    public static void main(String[] args) {
        int[] a = { 1, 3, 4, 6, 7, 9, 10 };
        int target = 8;
        int positionOfTarget = m(a, target);
        System.out.println(positionOfTarget);
    }

    private static int m(int[] a, int target) {
        int left = 0;
        int right = a.length - 1;
        while (left < right) {
            int mid = (left + right) / 2;
            if (a[mid] < target) {
                left = mid+1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
