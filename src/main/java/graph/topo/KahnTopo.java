package graph.topo;

import graph.metrics.Metrics;
import java.util.*;

public class KahnTopo {

    public static List<Integer> topoSort(Map<Integer, List<Integer>> adj, Metrics metrics) {
        Map<Integer, Integer> indeg = new HashMap<>();
        for (Integer u : adj.keySet()) indeg.put(u, 0);
        for (Map.Entry<Integer, List<Integer>> e : adj.entrySet()) {
            for (Integer v : e.getValue()) {
                indeg.put(v, indeg.getOrDefault(v, 0) + 1);
            }
        }

        Deque<Integer> q = new ArrayDeque<>();
        for (Map.Entry<Integer, Integer> e : indeg.entrySet())
            if (e.getValue() == 0)
                q.add(e.getKey());

        List<Integer> order = new ArrayList<>();

        while (!q.isEmpty()) {
            int u = q.remove();
            metrics.kahnPop++;
            order.add(u);
            for (int v : adj.getOrDefault(u, List.of())) {
                indeg.put(v, indeg.get(v) - 1);
                metrics.kahnPush++;
                if (indeg.get(v) == 0)
                    q.add(v);
            }
        }

        if (order.size() != adj.size())
            throw new IllegalStateException("Graph contains a cycle!");

        return order;
    }
}
