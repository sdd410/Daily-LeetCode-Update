package graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 399. Evaluate Division
 */
public class EvaluateDivision {

    static class Node {
        String value;
        double edge;

        Node(String value, double edge) {
            this.value = value;
            this.edge = edge;
        }
    }

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, List<Node>> graph = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            List<Node> nodes;
            List<String> equation = equations.get(i);

            Node nbr = new Node(equation.get(1), values[i]);
            nodes = graph.getOrDefault(equation.get(0), new ArrayList<>());
            nodes.add(nbr);
            graph.put(equation.get(0), nodes);

            nbr = new Node(equation.get(0), 1.0 / values[i]);
            nodes = graph.getOrDefault(equation.get(1), new ArrayList<>());
            nodes.add(nbr);
            graph.put(equation.get(1), nodes);
        }

        double[] ans = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {
            List<String> query = queries.get(i);

            if (graph.containsKey(query.get(0)) && graph.containsKey(query.get(1))) {
                ans[i] = solve(query.get(0), query.get(1), graph, 1.0, new HashSet<>());
            } else {
                ans[i] = -1.0;
            }
        }

        return ans;
    }

    private double solve(String node, String target, Map<String, List<Node>> graph, double ans, Set<String> vis) {
        if (node.equals(target)) return ans;
        if (!vis.add(node)) return -1.0;

        List<Node> nbrs = graph.get(node);
        for (Node nbr : nbrs) {
            double val = solve(nbr.value, target, graph, ans * nbr.edge, vis);
            if (val != -1.0) return val;
        }

        return -1.0;
    }
}
