package intervals;

import java.util.Arrays;

/**
 * 56. Merge Intervals
 */
public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][];
        }
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int[][] result = new int[intervals.length][2];
        result[0] = intervals[0];
        int last = 0;                                   // index of the last merged interval

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= result[last][1]) {   // overlaps (touching counts)
                result[last][1] = Math.max(result[last][1], intervals[i][1]);
            } else {
                result[++last] = intervals[i];          // start a new merged interval
            }
        }

        return Arrays.copyOf(result, last + 1);         // drop the unused rows
    }
}
