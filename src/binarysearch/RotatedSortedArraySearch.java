package binarysearch;

public class RotatedSortedArraySearch {
    public static void main(String[] args) {
        int[] arr = { 6, 7, 8, 9, 10, 1, 2, 3, 4, 5 };
        int target = 1;
        int position = function(arr, target);
        System.out.println("The position of target is " + position);
    }

    private static int function(int[] a, int target) {
        int left = 0;
        int right = a.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (a[mid] == target) {
                return mid;
            } else if (a[left] <= a[mid]) {
                if (a[mid] >= target && a[left] <= target) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (a[mid] <= target && a[right] >= target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}
