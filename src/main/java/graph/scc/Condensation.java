package graph.scc;

import graph.util.Graph;
import java.util.*;

/**
 * Класс для построения графа-конденсации (DAG) из списка компонент SCC.
 * Каждая компонента становится вершиной нового графа.
 */
public class Condensation {

    // Внутренний класс, представляющий граф компонент
    public static class CondGraph {
        public Map<Integer, List<Integer>> adj = new HashMap<>();     // список смежности
        public Map<Integer, List<String>> compNodes = new HashMap<>(); // вершины внутри каждой компоненты
    }

    public CondGraph build(List<List<String>> comps, Graph g) {
        Map<String, Integer> nodeToComp = new HashMap<>();

        // Каждой вершине — номер компоненты
        for (int i = 0; i < comps.size(); i++) {
            for (String n : comps.get(i)) {
                nodeToComp.put(n, i);
            }
        }

        CondGraph cg = new CondGraph();

        // Добавляем список вершин для каждой компоненты
        for (int i = 0; i < comps.size(); i++) {
            cg.compNodes.put(i, new ArrayList<>(comps.get(i)));
            cg.adj.putIfAbsent(i, new ArrayList<>());
        }

        // Добавляем рёбра между компонентами
        for (Graph.Edge e : g.edges) {
            int a = nodeToComp.get(e.from);
            int b = nodeToComp.get(e.to);
            if (a != b) {
                // добавляем ребро между компонентами, если его ещё нет
                cg.adj.computeIfAbsent(a, k -> new ArrayList<>());
                if (!cg.adj.get(a).contains(b)) {
                    cg.adj.get(a).add(b);
                }
            }
        }

        return cg;
    }
}
