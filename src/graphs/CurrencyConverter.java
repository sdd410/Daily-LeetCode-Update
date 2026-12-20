package graphs;

/*
* Currency Converter

You are given a list of exchange rates. Each rate has a source currency,
a target currency and a rate, e.g. ("USD", "EUR", 0.9) and ("EUR", "INR", 90).

Implement convert(String from, String to, double amount) which returns the
converted amount.

Requirements:
  • Conversions can go through other currencies (USD -> INR goes via EUR).
  • Reverse conversions work too (INR -> USD uses 1 / rate along the path).
  • If no path exists, throw an exception.
  • Converting a currency to itself returns the same amount.

Example:
Rates: ("USD", "EUR", 0.9), ("EUR", "INR", 90)
  • convert("USD", "EUR", 100) = 90
  • convert("USD", "INR", 1)   = 81      (1 * 0.9 * 90)
  • convert("INR", "USD", 81)  = 1       (81 * 1/90 * 1/0.9)
  • convert("USD", "JPY", 1)   -> throws (no JPY rate)

Approach:
  Treat currencies as nodes of a graph. Every rate A -> B with value r adds
  two edges: A -> B with weight r and B -> A with weight 1/r. A conversion is
  a BFS from `from`, multiplying weights along the way, until `to` is reached.
  Any path gives the same answer as long as the rates are consistent.

Complexity: O(V + E) per conversion, where V = currencies, E = rates.

Run:  java -cp out graphs.CurrencyConverter
*/

import java.util.*;

public class CurrencyConverter {

    // one exchange rate: 1 unit of `from` = `rate` units of `to`
    public record Rate(String from, String to, double rate) {}

    // currency -> (neighbour currency -> multiplier)
    private final Map<String, Map<String, Double>> graph = new HashMap<>();

    public CurrencyConverter(List<Rate> rates) {
        for (Rate r : rates) {
            if (!Double.isFinite(r.rate()) || r.rate() <= 0) {
                throw new IllegalArgumentException("Rate must be positive: " + r);
            }
            graph.computeIfAbsent(r.from(), k -> new HashMap<>()).put(r.to(), r.rate());
            graph.computeIfAbsent(r.to(), k -> new HashMap<>()).put(r.from(), 1.0 / r.rate());
        }
    }

    public double convert(String from, String to, double amount) {
        // 1. same currency: nothing to convert
        if (from.equals(to)) {
            return amount;
        }
        if (!graph.containsKey(from) || !graph.containsKey(to)) {
            throw new IllegalArgumentException("No conversion path from " + from + " to " + to);
        }

        // 2. BFS, carrying the amount converted so far into each currency
        Map<String, Double> value = new HashMap<>();
        Deque<String> queue = new ArrayDeque<>();
        value.put(from, amount);
        queue.add(from);

        while (!queue.isEmpty()) {
            String cur = queue.poll();
            if (cur.equals(to)) {
                return value.get(cur);
            }
            for (Map.Entry<String, Double> e : graph.get(cur).entrySet()) {
                if (!value.containsKey(e.getKey())) {
                    value.put(e.getKey(), value.get(cur) * e.getValue());
                    queue.add(e.getKey());
                }
            }
        }

        // 3. `to` was never reached
        throw new IllegalArgumentException("No conversion path from " + from + " to " + to);
    }

    // ---------------- test harness (no need to edit) ----------------
    public static void main(String[] args) {
        CurrencyConverter c = new CurrencyConverter(List.of(
                new Rate("USD", "EUR", 0.9),
                new Rate("EUR", "INR", 90),
                new Rate("GBP", "CHF", 1.1)   // separate island, not linked to USD
        ));
        int passed = 0, total = 0;

        Object[][] tests = {
            // { from, to, amount, expected (null = must throw), description }
            { "USD", "EUR", 100.0, 90.0,  "direct rate" },
            { "USD", "INR", 1.0,   81.0,  "through EUR" },
            { "INR", "USD", 81.0,  1.0,   "reverse through EUR" },
            { "USD", "JPY", 1.0,   null,  "unknown currency throws" },
            { "EUR", "USD", 90.0,  100.0, "direct reverse" },
            { "USD", "USD", 42.0,  42.0,  "same currency" },
            { "JPY", "JPY", 5.0,   5.0,   "same unknown currency" },
            { "USD", "EUR", 0.0,   0.0,   "zero amount" },
            { "USD", "GBP", 1.0,   null,  "no path between islands throws" },
            { "CHF", "GBP", 11.0,  10.0,  "reverse in other island" },
        };

        for (Object[] t : tests) {
            total++;
            String from = (String) t[0], to = (String) t[1];
            double amount = (Double) t[2];
            Double expected = (Double) t[3];
            String got;
            boolean ok;
            try {
                double result = c.convert(from, to, amount);
                got = String.valueOf(result);
                ok = expected != null && Math.abs(result - expected) < 1e-9;
            } catch (IllegalArgumentException ex) {
                got = "exception";
                ok = expected == null;
            }
            if (ok) passed++;
            System.out.printf("%s  %-32s expected=%s got=%s%n",
                    ok ? "PASS" : "FAIL", t[4], expected == null ? "exception" : expected, got);
        }

        System.out.printf("%nPassed %d / %d%n", passed, total);
    }
}
