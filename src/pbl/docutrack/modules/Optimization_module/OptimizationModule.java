package pbl.docutrack.modules.Optimization_module;

import pbl.docutrack.Document;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OptimizationModule {
    public List<ProcessingTask> activitySelection(List<ProcessingTask> tasks) {
        List<ProcessingTask> sorted = tasks.stream().sorted(Comparator.comparingInt(ProcessingTask::end)).toList();
        List<ProcessingTask> selected = new ArrayList<>();
        int lastEnd = -1;
        for (ProcessingTask task : sorted) {
            if (task.start() >= lastEnd) {
                selected.add(task);
                lastEnd = task.end();
            }
        }
        return selected;
    }

    public int fractionalKnapsackValue(List<Document> documents, int capacityMb) {
        List<Document> sorted = documents.stream()
                .sorted(Comparator.comparingDouble((Document document) -> (double) document.accessCount() / document.backupSizeMb()).reversed())
                .toList();
        double value = 0;
        int remaining = capacityMb;
        for (Document document : sorted) {
            if (remaining <= 0) {
                break;
            }
            int take = Math.min(remaining, document.backupSizeMb());
            value += take * ((double) document.accessCount() / document.backupSizeMb());
            remaining -= take;
        }
        return (int) Math.round(value);
    }

    public int zeroOneKnapsackValue(List<Document> documents, int capacityMb) {
        int[] dp = new int[capacityMb + 1];
        for (Document document : documents) {
            for (int capacity = capacityMb; capacity >= document.backupSizeMb(); capacity--) {
                dp[capacity] = Math.max(dp[capacity], dp[capacity - document.backupSizeMb()] + document.accessCount());
            }
        }
        return dp[capacityMb];
    }

    public int longestIncreasingUsageTrend(List<Document> documents) {
        int[] dp = new int[documents.size()];
        int best = 0;
        for (int i = 0; i < documents.size(); i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (documents.get(j).accessCount() < documents.get(i).accessCount()) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            best = Math.max(best, dp[i]);
        }
        return best;
    }

    public record ProcessingTask(String name, int start, int end) {
    }
}
