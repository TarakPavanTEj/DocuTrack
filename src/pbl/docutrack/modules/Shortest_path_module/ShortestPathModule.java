package pbl.docutrack.modules.Shortest_path_module;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class ShortestPathModule {
    private final Map<Integer, Map<Integer, Integer>> graph = new LinkedHashMap<>();

    public ShortestPathModule(Map<Integer, Set<Integer>> references) {
        for (Map.Entry<Integer, Set<Integer>> entry : references.entrySet()) {
            graph.putIfAbsent(entry.getKey(), new LinkedHashMap<>());
            for (int to : entry.getValue()) {
                graph.putIfAbsent(to, new LinkedHashMap<>());
                graph.get(entry.getKey()).put(to, Math.max(1, Math.abs(entry.getKey() - to) / 10));
            }
        }
    }

    public List<Integer> dijkstraPath(int source, int target) {
        Map<Integer, Integer> distances = new HashMap<>();
        Map<Integer, Integer> previous = new HashMap<>();
        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(item -> item[1]));
        for (int node : graph.keySet()) {
            distances.put(node, Integer.MAX_VALUE / 4);
        }
        distances.put(source, 0);
        queue.add(new int[]{source, 0});
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            if (current[1] != distances.get(current[0])) {
                continue;
            }
            for (Map.Entry<Integer, Integer> edge : graph.getOrDefault(current[0], Map.of()).entrySet()) {
                int candidate = current[1] + edge.getValue();
                if (candidate < distances.getOrDefault(edge.getKey(), Integer.MAX_VALUE / 4)) {
                    distances.put(edge.getKey(), candidate);
                    previous.put(edge.getKey(), current[0]);
                    queue.add(new int[]{edge.getKey(), candidate});
                }
            }
        }
        return rebuildPath(source, target, previous);
    }

    public Map<Integer, Integer> bellmanFord(int source) {
        Map<Integer, Integer> distances = new HashMap<>();
        for (int node : graph.keySet()) {
            distances.put(node, Integer.MAX_VALUE / 4);
        }
        distances.put(source, 0);
        for (int i = 0; i < graph.size() - 1; i++) {
            for (Map.Entry<Integer, Map<Integer, Integer>> from : graph.entrySet()) {
                for (Map.Entry<Integer, Integer> to : from.getValue().entrySet()) {
                    int candidate = distances.get(from.getKey()) + to.getValue();
                    if (candidate < distances.get(to.getKey())) {
                        distances.put(to.getKey(), candidate);
                    }
                }
            }
        }
        return distances;
    }

    public Map<Integer, Map<Integer, Integer>> floydWarshall() {
        int infinity = Integer.MAX_VALUE / 4;
        Map<Integer, Map<Integer, Integer>> distance = new LinkedHashMap<>();
        for (int i : graph.keySet()) {
            distance.put(i, new LinkedHashMap<>());
            for (int j : graph.keySet()) {
                distance.get(i).put(j, i == j ? 0 : infinity);
            }
            for (Map.Entry<Integer, Integer> edge : graph.get(i).entrySet()) {
                distance.get(i).put(edge.getKey(), edge.getValue());
            }
        }
        for (int k : graph.keySet()) {
            for (int i : graph.keySet()) {
                for (int j : graph.keySet()) {
                    int throughK = distance.get(i).get(k) + distance.get(k).get(j);
                    if (throughK < distance.get(i).get(j)) {
                        distance.get(i).put(j, throughK);
                    }
                }
            }
        }
        return distance;
    }

    public List<Integer> topologicalWorkflow() {
        Map<Integer, Integer> indegree = new HashMap<>();
        for (int node : graph.keySet()) {
            indegree.putIfAbsent(node, 0);
            for (int to : graph.get(node).keySet()) {
                indegree.put(to, indegree.getOrDefault(to, 0) + 1);
            }
        }
        ArrayDeque<Integer> ready = new ArrayDeque<>();
        for (Map.Entry<Integer, Integer> entry : indegree.entrySet()) {
            if (entry.getValue() == 0) {
                ready.add(entry.getKey());
            }
        }
        List<Integer> order = new ArrayList<>();
        while (!ready.isEmpty()) {
            int current = ready.remove();
            order.add(current);
            for (int to : graph.getOrDefault(current, Map.of()).keySet()) {
                indegree.put(to, indegree.get(to) - 1);
                if (indegree.get(to) == 0) {
                    ready.add(to);
                }
            }
        }
        return order;
    }

    private List<Integer> rebuildPath(int source, int target, Map<Integer, Integer> previous) {
        ArrayDeque<Integer> path = new ArrayDeque<>();
        Set<Integer> seen = new HashSet<>();
        int current = target;
        while (current != source && previous.containsKey(current) && seen.add(current)) {
            path.addFirst(current);
            current = previous.get(current);
        }
        if (current == source) {
            path.addFirst(source);
        }
        return new ArrayList<>(path);
    }
}
