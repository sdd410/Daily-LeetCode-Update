/*
* Optimizing Resource Utilization

You are given n tasks in an ML pipeline. Each task:
  • Requires exactly one resource
  • Runs during a time interval from start[i] to end[i] (both inclusive)

Two tasks overlap if their time intervals share any common time unit.
Tasks that overlap cannot be assigned to the same resource.

Determine the minimum number of resources required so that:
  • Every task is assigned a resource
  • No two overlapping tasks are assigned to the same resource

Return the minimum number of resources needed to execute all tasks.

Example:
Input:  n = 5, start = [1, 8, 3, 9, 6], end = [7, 9, 6, 14, 7]
Output: 3
Explanation (one optimal schedule, inclusive times):
  • Resource 1: [(1, 7), (8, 9)]
  • Resource 2: [(3, 6), (9, 14)]
  • Resource 3: [(6, 7)]

Note: because intervals are INCLUSIVE, (1, 5) and (5, 10) overlap at time 5,
but (1, 4) and (5, 8) do not.

Constraints:
  • 1 <= n <= 2 * 10^5
  • 1 <= start[i] <= end[i] <= 10^9

Run:  java OptimizingResourceUtilization.java   (from this folder)
*/

import java.util.*;

public class OptimizingResourceUtilization {

    public int minResources(int[] start, int[] end) {
        // TODO: your solution here
        int n = start.length;
        int[][] tasks = new int[n][];

        for (int i = 0; i < n; i ++) {
            tasks[i] = new int[]{start[i], end[i]};
        }

        Arrays.sort(tasks, Comparator.comparingInt(a -> a[0]));

        List<Integer> resourceEnd = new ArrayList<>();

        for (int[] task : tasks) {
            boolean assigned = false;
            for (int j = 0; j < resourceEnd.size(); j++) {
                if (resourceEnd.get(j) < task[0]) {
                    assigned = true;
                    resourceEnd.set(j, task[1]);
                    break;
                }
            }
            if (!assigned) {
                resourceEnd.add(task[1]);
            }
        }

        return resourceEnd.size();
    }

    // ---------------- test harness (no need to edit) ----------------
    public static void main(String[] args) {
        OptimizingResourceUtilization s = new OptimizingResourceUtilization();
        int passed = 0, total = 0;

        Object[][] tests = {
            // { start, end, expected, description }
            { new int[]{1, 8, 3, 9, 6}, new int[]{7, 9, 6, 14, 7}, 3, "problem example" },
            { new int[]{5},             new int[]{5},              1, "single task" },
            { new int[]{1, 5},          new int[]{5, 10},          2, "touching endpoints overlap (inclusive)" },
            { new int[]{1, 5},          new int[]{4, 8},           1, "back-to-back, no overlap" },
            { new int[]{2, 2, 2, 2},    new int[]{3, 3, 3, 3},     4, "all identical" },
            { new int[]{1, 2, 4, 6},    new int[]{10, 3, 5, 7},    2, "one long task covering short ones" },
            { new int[]{1, 3, 5, 7},    new int[]{2, 4, 6, 8},     1, "disjoint chain" },
            { new int[]{1, 2, 3, 4},    new int[]{4, 5, 6, 7},     4, "staircase all share time 4" },
            { new int[]{4, 1, 2},       new int[]{6, 3, 5},        2, "unsorted input" },
            { new int[]{1, 1000000000}, new int[]{1000000000, 1000000000}, 2, "max bounds" },
        };

        for (Object[] t : tests) {
            total++;
            int[] st = ((int[]) t[0]).clone();
            int[] en = ((int[]) t[1]).clone();
            int expected = (int) t[2];
            int got = s.minResources(st, en);
            boolean ok = got == expected;
            if (ok) passed++;
            System.out.printf("%s  %-42s expected=%d got=%d%n",
                    ok ? "PASS" : "FAIL", t[3], expected, got);
        }

        // Performance check: n = 2 * 10^5 should finish well under a second.
        int n = 200_000;
        int[] st = new int[n], en = new int[n];
        Random r = new Random(42);
        for (int i = 0; i < n; i++) {
            st[i] = 1 + r.nextInt(1_000_000_000);
            en[i] = st[i] + r.nextInt(1_000_000_000 - st[i] + 1);
        }
        long t0 = System.nanoTime();
        s.minResources(st, en);
        long ms = (System.nanoTime() - t0) / 1_000_000;
        System.out.printf("%nPerf (n=%d): %d ms %s%n", n, ms, ms < 1000 ? "OK" : "TOO SLOW");

        System.out.printf("%nPassed %d / %d%n", passed, total);
    }
}
