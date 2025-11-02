# Assignment 4 – Graph Algorithms for Smart Scheduling

## 1. Overview
This project implements three core graph algorithms in Java using Maven:
- **Strongly Connected Components (Tarjan’s Algorithm)**
- **Topological Sorting (Kahn’s Algorithm)**
- **Shortest and Longest Paths in Directed Acyclic Graphs (DAG)**

These algorithms are applied to graph data stored in JSON files.  
The project demonstrates detection of SCCs, graph condensation,  
topological ordering, and path computation for smart scheduling systems.

**Language:** Java  
**Build Tool:** Maven  
**JDK Version:** 17  
**Libraries:** Jackson Databind (for JSON parsing)

---

## 2. Data Summary

| Dataset | Nodes | Edges | Cyclic | Description |
|----------|--------|--------|---------|-------------|
| `small1.json` | 5 | 5 | Yes | Contains one SCC (A,B,C) and two independent nodes (D,E). |

Example of the dataset (`data/small1.json`):

```json
{
  "nodes": ["A", "B", "C", "D", "E"],
  "edges": [
    {"from": "A", "to": "B", "weight": 3},
    {"from": "B", "to": "C", "weight": 2},
    {"from": "C", "to": "A", "weight": 1},
    {"from": "B", "to": "D", "weight": 4},
    {"from": "D", "to": "E", "weight": 1}
  ]
}
3. Results
yaml
Копировать код
Input file: data/small1.json
Nodes: 5, Edges: 5

Strongly Connected Components (SCC): 3
  Component 0: [E]
  Component 1: [D]
  Component 2: [C, B, A]

Topological order of components: [2, 1, 0]

Results:
  Source component: 2
  Shortest distances: [5, 4, 0]
  Longest distances: [5, 4, 0]

Execution time: 65.6007 ms
Metrics:
  SCC dfs=5, edges=5
  Topo push=2, pop=3
  DAG relax=4
4. Analysis
SCC (Tarjan): Works in O(V + E). Detects cycles and separates independent subgraphs.

Topological Sort (Kahn): Orders DAG components for sequential processing.

DAG Shortest/Longest Paths: Uses dynamic programming with linear complexity.

Performance depends on graph density — more edges increase relaxation operations.

5. Conclusions
SCC helps decompose complex cyclic graphs into smaller DAG components.

Topological sorting is crucial for dependency resolution and scheduling.

DAG shortest/longest path algorithms are efficient for priority or time optimization tasks.

The approach scales well for graphs up to hundreds of nodes and edges.

6. How to Run
Open the project in IntelliJ IDEA.

Ensure JDK 17 is configured.

Run with the default dataset:

python
Копировать код
mvn compile exec:java -Dexec.mainClass="graph.Main"
Or directly from IDE:

css
Копировать код
Run → Main.main()
To use another dataset:

python
Копировать код
mvn compile exec:java -Dexec.mainClass="graph.Main" -Dexec.args="data/medium.json"