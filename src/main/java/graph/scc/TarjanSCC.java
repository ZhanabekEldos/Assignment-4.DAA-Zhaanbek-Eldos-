package graph.scc;

import graph.util.Graph;
import graph.metrics.Metrics;
import java.util.*;

public class TarjanSCC {
    private Map<String, Integer> index = new HashMap<>();
    private Map<String, Integer> lowlink = new HashMap<>();
    private Deque<String> stack = new ArrayDeque<>();
    private Set<String> onStack = new HashSet<>();
    private int idx = 0;
    private List<List<String>> components = new ArrayList<>();

    private Metrics metrics;

    public TarjanSCC(Metrics metrics) {
        this.metrics = metrics;
    }

    public List<List<String>> run(Graph g) {
        for (String v : g.nodes) {
            if (!index.containsKey(v))
                strongConnect(v, g);
        }
        return components;
    }

    private void strongConnect(String v, Graph g) {
        index.put(v, idx);
        lowlink.put(v, idx);
        idx++;
        stack.push(v);
        onStack.add(v);
        metrics.sccDfsVisits++;

        for (Graph.Edge e : g.adj.getOrDefault(v, List.of())) {
            metrics.sccEdges++;
            String w = e.to;
            if (!index.containsKey(w)) {
                strongConnect(w, g);
                lowlink.put(v, Math.min(lowlink.get(v), lowlink.get(w)));
            } else if (onStack.contains(w)) {
                lowlink.put(v, Math.min(lowlink.get(v), index.get(w)));
            }
        }

        if (lowlink.get(v).equals(index.get(v))) {
            List<String> comp = new ArrayList<>();
            String w;
            do {
                w = stack.pop();
                onStack.remove(w);
                comp.add(w);
            } while (!w.equals(v));
            components.add(comp);
        }
    }
}
