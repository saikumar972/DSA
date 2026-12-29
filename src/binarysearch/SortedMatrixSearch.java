package binarysearch;

public class SortedMatrixSearch {
    public static void main(String[] args) {
        int[][] a = {
                { 1, 2, 3, 4 }, // Row 0 (4 elements)
                { 5, 6, 7, 8 }, // Row 1 (4 elements)
                { 9, 10, 11, 12 } // Row 2 (4 elements)
        };
        int target = 111;
        boolean found = search(a, target);
        System.out.println(found);
    }

    private static boolean search(int[][] a, int target) {
        int rows = a.length;
        int columns = a[0].length;
        int size = rows * columns - 1;
        int left = 0;
        int right = size;
        while (left <= right) {
            int mid = (left + right) / 2;
            int midRow = mid / columns;
            int midColum = mid % columns;
            if (a[midRow][midColum] > target) {
                right = mid - 1;
            } else if (a[midRow][midColum] < target) {
                left = mid + 1;
            } else {
                return true;
            }
        }
        return false;
    }
}