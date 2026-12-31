package intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NumberOfOverlaps {

    public static void main(String[] args) {
        int[][] intervals = {
                {1, 5},
                {2, 6},
                {4, 8},
                {7, 9}
        };

        int result = numberOfOverlaps(intervals);

        System.out.println("Intervals: " + Arrays.deepToString(intervals));
        System.out.println("Maximum overlaps: " + result);
    }

    public static int numberOfOverlaps(int[][] intervals) {
        int count = 0;
        List<int[]> events = new ArrayList<>();

        for (int[] interval : intervals) {
            events.add(new int[]{interval[0], 1});
            events.add(new int[]{interval[1], -1});
        }

        events.sort((a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        int e = 0;

        for (int[] event : events) {
            if (event[1] == 1) {
                e++;
            } else {
                e--;
            }

            count = Math.max(count, e);
        }

        return count;
    }
}