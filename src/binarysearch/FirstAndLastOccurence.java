package binarysearch;

public class FirstAndLastOccurence {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 5, 5, 6, 6, 7, 9 };
        int target = 5;
        int[] result = firstAndLastOccurence(arr, target);
        for (int i : result) {
            System.out.println(i);
        }
    }

    private static int[] firstAndLastOccurence(int[] arr, int target) {
        int[] result = new int[2];
        int firstOccurence = firstOccurence(arr, target);
        int lastOccurence = lastOccurence(arr, target);
        result[0] = firstOccurence;
        result[1] = lastOccurence;
        return result;
    }

    private static int firstOccurence(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private static int lastOccurence(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int mid = (left + right) / 2 + 1;
            if (arr[mid] > target) {
                right = mid - 1;
            } else {
                left = mid;
            }
        }
        return left;
    }
}
