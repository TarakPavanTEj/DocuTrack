package pbl.docutrack.modules.Document_graph_module;

import pbl.docutrack.Document;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class DocumentGraph {
    private final Map<Integer, Set<Integer>> adjacency = new LinkedHashMap<>();

    public DocumentGraph(List<Document> documents) {
        for (Document document : documents) {
            adjacency.putIfAbsent(document.id(), new LinkedHashSet<>());
            for (int reference : document.references()) {
                adjacency.putIfAbsent(reference, new LinkedHashSet<>());
                adjacency.get(document.id()).add(reference);
            }
        }
    }

    public List<Integer> bfs(int start) {
        List<Integer> visitedOrder = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        visited.add(start);
        while (!queue.isEmpty()) {
            int current = queue.remove();
            visitedOrder.add(current);
            for (int next : adjacency.getOrDefault(current, Set.of())) {
                if (visited.add(next)) {
                    queue.add(next);
                }
            }
        }
        return visitedOrder;
    }

    public boolean hasCycle() {
        Set<Integer> visiting = new HashSet<>();
        Set<Integer> visited = new HashSet<>();
        for (int node : adjacency.keySet()) {
            if (hasCycle(node, visiting, visited)) {
                return true;
            }
        }
        return false;
    }

    public List<String> minimumSpanningTreeEdges() {
        Map<Integer, List<Edge>> undirected = new HashMap<>();
        for (Map.Entry<Integer, Set<Integer>> entry : adjacency.entrySet()) {
            for (int to : entry.getValue()) {
                int weight = Math.abs(entry.getKey() - to);
                undirected.computeIfAbsent(entry.getKey(), ignored -> new ArrayList<>()).add(new Edge(entry.getKey(), to, weight));
                undirected.computeIfAbsent(to, ignored -> new ArrayList<>()).add(new Edge(to, entry.getKey(), weight));
            }
        }
        List<String> result = new ArrayList<>();
        if (undirected.isEmpty()) {
            return result;
        }
        Set<Integer> used = new HashSet<>();
        PriorityQueue<Edge> queue = new PriorityQueue<>((a, b) -> Integer.compare(a.weight, b.weight));
        int start = undirected.keySet().iterator().next();
        used.add(start);
        queue.addAll(undirected.getOrDefault(start, List.of()));
        while (!queue.isEmpty() && used.size() < undirected.size()) {
            Edge edge = queue.poll();
            if (!used.add(edge.to)) {
                continue;
            }
            result.add(edge.from + " -> " + edge.to + " (w=" + edge.weight + ")");
            queue.addAll(undirected.getOrDefault(edge.to, List.of()));
        }
        return result;
    }

    public Map<Integer, Set<Integer>> adjacency() {
        return adjacency;
    }

    private boolean hasCycle(int node, Set<Integer> visiting, Set<Integer> visited) {
        if (visited.contains(node)) {
            return false;
        }
        if (!visiting.add(node)) {
            return true;
        }
        for (int next : adjacency.getOrDefault(node, Set.of())) {
            if (hasCycle(next, visiting, visited)) {
                return true;
            }
        }
        visiting.remove(node);
        visited.add(node);
        return false;
    }

    private record Edge(int from, int to, int weight) {
    }
}
