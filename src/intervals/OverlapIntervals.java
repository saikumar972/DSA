package intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OverlapIntervals {
    public static void main(String[] args) {
        int[][] interval1 = {
                { 0, 2 },
                { 5, 10 },
                { 13, 23 },
                { 24, 25 }
        };

        int[][] interval2 = {
                { 1, 5 },
                { 8, 12 },
                { 15, 24 },
                { 25, 26 }
        };
        int[][] result = overlap(interval1, interval2);
        System.out.println(Arrays.deepToString(result));
    }

    public static int[][] overlap(int[][] interval1, int[][] interval2) {
        int i = 0;
        int j = 0;
        // declare result
        List<int[]> result = new ArrayList<>();
        while (i < interval1.length && j < interval2.length) {
            int start = Math.max(interval1[i][0], interval2[j][0]);
            int end = Math.min(interval1[i][1], interval2[j][1]);

            if (start <= end) {
                result.add(new int[] { start, end });
            }
            if (interval1[i][1] < interval2[j][1]) {
                i++;
            } else {
                j++;
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}
