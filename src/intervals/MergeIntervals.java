package intervals;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class MergeIntervals {

    public static void main(String[] args) {

        int[][] intervals = {
                { 1, 3 },
                { 2, 6 },
                { 8, 10 },
                { 15, 18 }
        };

        int[][] result = merge(intervals);

        System.out.println(Arrays.deepToString(result));
    }

    public static int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return intervals;
        }

        // 1. Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // 2. Declare a list to store merged intervals
        List<int[]> merged = new ArrayList<>();

        // 3. Iterate through intervals
        for (int[] interval : intervals) {
            int start = interval[0];
            int end = interval[1];

            if (merged.isEmpty()) {
                merged.add(interval);
            } else {
                int[] previous = merged.get(merged.size() - 1);
                int previousEnd = previous[1];

                if (previousEnd >= start) {
                    // Overlapping intervals: update end in place
                    previous[1] = Math.max(previousEnd, end);
                } else {
                    // Non-overlapping intervals
                    merged.add(interval);
                }
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }
}