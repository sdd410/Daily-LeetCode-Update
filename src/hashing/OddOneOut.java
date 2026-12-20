package hashing;

/*
* Odd One Out

You are given a list of strings containing only uppercase English letters.
All strings in the list have the same length.

For each string, calculate the difference between adjacent letters based on
their alphabetical positions (e.g., 'B' - 'A' = 1, 'C' - 'A' = 2).
These differences form the string's DIFFERENCE PATTERN.

In the list, all strings except one share the same difference pattern.
Identify and return the string with the unique difference pattern.

Example:
Input:  series = ["ACB", "BDC", "CED", "DEF"]
Output: "DEF"
Explanation:
  • "ACB": ('C' - 'A', 'B' - 'C') = (+2, -1)
  • "BDC": ('D' - 'B', 'C' - 'D') = (+2, -1)
  • "CED": ('E' - 'C', 'D' - 'E') = (+2, -1)
  • "DEF": ('E' - 'D', 'F' - 'E') = (+1, +1)
  The first three strings share the pattern (+2, -1),
  while "DEF" has a different pattern (+1, +1).

Constraints:
  • 3 <= series.length <= 26
  • 2 <= series[i].length() <= 26
  • All strings contain uppercase English letters only.
  • Within a test case, all strings are of equal length.

Run:  java -cp out hashing.OddOneOut
*/

import java.util.*;

public class OddOneOut {

    public String findOddOneOut(String[] series) {
        // 1. build the difference pattern for every string
        List<String> patterns = new ArrayList<>();
        for (String s : series) {
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i < s.length(); i++) {
                sb.append(s.charAt(i) - s.charAt(i - 1)).append(",");
            }
            patterns.add(sb.toString());
        }

        // 2. count how many strings share each pattern
        Map<String, Integer> count = new HashMap<>();
        for (String p : patterns) {
            count.put(p, count.getOrDefault(p, 0) + 1);
        }

        // 3. the string whose pattern appears only once is the answer
        for (int i = 0; i < series.length; i++) {
            if (count.get(patterns.get(i)) == 1) {
                return series[i];
            }
        }
        return "";
    }

    // ---------------- test harness (no need to edit) ----------------
    public static void main(String[] args) {
        OddOneOut s = new OddOneOut();
        int passed = 0, total = 0;

        // 26 strings "AAA".."ZZZ" (pattern 0,0) with "MMM" swapped for "MNM" (pattern +1,-1)
        String[] maxSeries = new String[26];
        for (int i = 0; i < 26; i++) {
            char c = (char) ('A' + i);
            maxSeries[i] = "" + c + c + c;
        }
        maxSeries[12] = "MNM";

        Object[][] tests = {
            // { series, expected, description }
            { new String[]{"ACB", "BDC", "CED", "DEF"},           "DEF",   "problem example" },
            { new String[]{"AB", "CE", "DF", "EG"},               "AB",    "odd one is first" },
            { new String[]{"ABC", "XYZ", "ACE", "MNO"},           "ACE",   "odd one in the middle" },
            { new String[]{"AZ", "BZ", "AY"},                     "AZ",    "minimum size, length 2" },
            { new String[]{"BA", "CB", "AB"},                     "AB",    "same magnitude, opposite sign" },
            { new String[]{"AAA", "BBB", "ABA", "ZZZ"},           "ABA",   "zero differences" },
            { new String[]{"ABCDE", "BCDEF", "CDEFH", "DEFGH"},   "CDEFH", "differs only in last step" },
            { new String[]{"AAAAAAAAAAAAAAAAAAAAAAAAAA",
                           "BBBBBBBBBBBBBBBBBBBBBBBBBB",
                           "ABCDEFGHIJKLMNOPQRSTUVWXYZ"},          "ABCDEFGHIJKLMNOPQRSTUVWXYZ", "maximum string length" },
            { maxSeries,                                          "MNM",   "maximum list size (26)" },
            { new String[]{"ZB", "YA", "AY"},                     "AY",    "large negative vs positive jumps" },
        };

        for (Object[] t : tests) {
            total++;
            String[] series = ((String[]) t[0]).clone();
            String expected = (String) t[1];
            String got = s.findOddOneOut(series);
            boolean ok = expected.equals(got);
            if (ok) passed++;
            System.out.printf("%s  %-34s expected=%s got=%s%n",
                    ok ? "PASS" : "FAIL", t[2], expected, got);
        }

        System.out.printf("%nPassed %d / %d%n", passed, total);
    }
}
