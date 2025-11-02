package graph.util;

import java.util.*;
import java.io.*;
import com.fasterxml.jackson.databind.*;

/**
 * Класс для чтения и хранения ориентированного графа из JSON.
 * JSON-формат: { "nodes": [...], "edges": [{"from":..,"to":..,"weight":..}, ...] }
 */
public class Graph {
    public static class Edge {
        public String from, to;
        public long weight;
    }

    public Set<String> nodes = new LinkedHashSet<>();
    public List<Edge> edges = new ArrayList<>();
    public Map<String, List<Edge>> adj = new HashMap<>();

    public static Graph fromJson(File f) throws IOException {
        ObjectMapper m = new ObjectMapper();
        JsonNode root = m.readTree(f);
        Graph g = new Graph();

        for (JsonNode n : root.get("nodes"))
            g.nodes.add(n.asText());

        for (JsonNode e : root.get("edges")) {
            Edge edge = new Edge();
            edge.from = e.get("from").asText();
            edge.to = e.get("to").asText();
            edge.weight = e.has("weight") ? e.get("weight").asLong() : 1;
            g.edges.add(edge);
            g.adj.computeIfAbsent(edge.from, k -> new ArrayList<>()).add(edge);
            g.adj.putIfAbsent(edge.to, new ArrayList<>());
        }

        for (String node : g.nodes)
            g.adj.putIfAbsent(node, new ArrayList<>());

        return g;
    }
}
