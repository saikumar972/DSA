package intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InsertInterval {
    public static void main(String[] args) {
        int[][] intervals = {
                { 1, 3 },
                { 4, 6 }
        };
        int[] insertInterval = { 2, 5 };
        int[][] result = insert(intervals, insertInterval);
        System.out.println(Arrays.deepToString(result));
        int[][] result2 = insert2(intervals, insertInterval);
        System.out.println(Arrays.deepToString(result2));

    }

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>(Arrays.asList(intervals));
        result.add(newInterval);
        result.sort((a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> result2 = new ArrayList<>();
        for (int[] interval : result) {
            if (result2.isEmpty()) {
                result2.add(interval);
            } else {
                int[] curr = interval;
                int[] prev = result2.get(result2.size() - 1);
                if (prev[1] >= curr[0]) {
                    prev[1] = Math.max(prev[1], curr[1]);
                } else {
                    result2.add(interval);
                }
            }
        }
        return result2.toArray(new int[result2.size()][]);
    }

    public static int[][] insert2(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0;
        int n = intervals.length;
        // ading before new interval
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }
        // Phase 2: Merge overlapping intervals
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }

        result.add(newInterval);

        // Phase 3: Add remaining intervals
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }
        return result.toArray(new int[result.size()][]);
    }
}
