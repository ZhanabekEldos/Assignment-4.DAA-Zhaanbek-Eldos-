package graph;

import graph.util.Graph;
import graph.scc.*;
import graph.topo.*;
import graph.dagsp.*;
import graph.metrics.Metrics;

import java.io.File;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // 1. Select input file
        File file = new File(args.length > 0 ? args[0] : "data/small1.json");
        System.out.println("Input file: " + file.getPath());

        // 2. Load the graph
        Graph g = Graph.fromJson(file);
        System.out.println("Nodes: " + g.nodes.size() + ", Edges: " + g.edges.size());

        Metrics metrics = new Metrics();
        metrics.tic();

        // 3. Run Tarjan SCC
        TarjanSCC tarjan = new TarjanSCC(metrics);
        List<List<String>> components = tarjan.run(g);
        System.out.println("\nStrongly Connected Components (SCC): " + components.size());
        for (int i = 0; i < components.size(); i++) {
            System.out.println("  Component " + i + ": " + components.get(i));
        }

        // 4. Build condensation graph
        Condensation condensation = new Condensation();
        Condensation.CondGraph condGraph = condensation.build(components, g);

        // 5. Topological sort
        List<Integer> topoOrder = KahnTopo.topoSort(condGraph.adj, metrics);
        System.out.println("\nTopological order of components: " + topoOrder);

        // 6. Build DAG adjacency with edge weights
        DagShortestPaths.Adj dagAdj = new DagShortestPaths.Adj();
        Map<String, Integer> nodeToComp = new HashMap<>();
        for (int i = 0; i < components.size(); i++) {
            for (String node : components.get(i)) {
                nodeToComp.put(node, i);
            }
        }

        for (Graph.Edge e : g.edges) {
            int a = nodeToComp.get(e.from);
            int b = nodeToComp.get(e.to);
            if (a == b) continue; // skip internal SCC edges
            dagAdj.adj.computeIfAbsent(a, k -> new ArrayList<>());
            dagAdj.adj.get(a).add(new DagShortestPaths.Adj.Edge(b, e.weight));
        }

        // 7. Run shortest and longest path algorithms
        int n = condGraph.adj.size();
        int src = topoOrder.get(0);
        long[] shortest = DagShortestPaths.shortestFrom(n, dagAdj, topoOrder, src, metrics);
        long[] longest = DagShortestPaths.longestFrom(n, dagAdj, topoOrder, src, metrics);

        long elapsed = metrics.tocNs();

        // 8. Print results
        System.out.println("\nResults:");
        System.out.println("  Source component: " + src);
        System.out.println("  Shortest distances: " + Arrays.toString(shortest));
        System.out.println("  Longest distances: " + Arrays.toString(longest));
        System.out.println("\nExecution time: " + (elapsed / 1_000_000.0) + " ms");
        System.out.println(metrics.summary());
    }
}
