package graph.dagsp;

import graph.metrics.Metrics;
import java.util.*;

public class DagShortestPaths {

    public static class Adj {
        public Map<Integer, List<Edge>> adj = new HashMap<>();
        public static class Edge {
            public int to;
            public long w;
            public Edge(int to, long w) { this.to = to; this.w = w; }
        }
    }

    public static long[] shortestFrom(int n, Adj graph, List<Integer> topo, int src, Metrics metrics) {
        final long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int u : topo) {
            if (dist[u] == INF) continue;
            for (Adj.Edge e : graph.adj.getOrDefault(u, List.of())) {
                metrics.dagRelaxations++;
                if (dist[e.to] > dist[u] + e.w)
                    dist[e.to] = dist[u] + e.w;
            }
        }
        return dist;
    }

    public static long[] longestFrom(int n, Adj graph, List<Integer> topo, int src, Metrics metrics) {
        final long NEG = Long.MIN_VALUE / 4;
        long[] dist = new long[n];
        Arrays.fill(dist, NEG);
        dist[src] = 0;

        for (int u : topo) {
            if (dist[u] == NEG) continue;
            for (Adj.Edge e : graph.adj.getOrDefault(u, List.of())) {
                metrics.dagRelaxations++;
                if (dist[e.to] < dist[u] + e.w)
                    dist[e.to] = dist[u] + e.w;
            }
        }
        return dist;
    }
}
