package graph.metrics;

/**
 * Класс для измерения производительности и подсчёта операций.
 * Используется для оценки алгоритмов SCC, TopoSort, DAG-SP.
 */
public class Metrics {
    public long sccDfsVisits = 0;
    public long sccEdges = 0;
    public long kahnPush = 0;
    public long kahnPop = 0;
    public long dagRelaxations = 0;

    private long startTimeNs;

    /** Запуск таймера */
    public void tic() {
        startTimeNs = System.nanoTime();
    }

    /** Остановка таймера и возврат прошедшего времени в наносекундах */
    public long tocNs() {
        return System.nanoTime() - startTimeNs;
    }

    /** Удобный формат вывода результатов */
    public String summary() {
        return String.format(
                "Metrics:\n" +
                        "  SCC dfs=%d, edges=%d\n" +
                        "  Topo push=%d, pop=%d\n" +
                        "  DAG relax=%d",
                sccDfsVisits, sccEdges, kahnPush, kahnPop, dagRelaxations
        );
    }
}
