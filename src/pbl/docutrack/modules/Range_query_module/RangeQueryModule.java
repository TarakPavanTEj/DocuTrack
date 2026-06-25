package pbl.docutrack.modules.Range_query_module;

import pbl.docutrack.Document;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;

public class RangeQueryModule {
    private final List<Document> byDate;
    private final LocalDate baseDate;
    private final FenwickTree usageTotals;
    private final SegmentTree accessFrequency;

    public RangeQueryModule(List<Document> documents) {
        byDate = documents.stream().sorted(Comparator.comparing(Document::createdOn)).toList();
        baseDate = byDate.get(0).createdOn();
        int span = (int) ChronoUnit.DAYS.between(baseDate, byDate.get(byDate.size() - 1).createdOn()) + 1;
        usageTotals = new FenwickTree(span);
        int[] accessValues = new int[byDate.size()];
        for (int i = 0; i < byDate.size(); i++) {
            Document document = byDate.get(i);
            usageTotals.add(dayIndex(document.createdOn()), document.accessCount());
            accessValues[i] = document.accessCount();
        }
        accessFrequency = new SegmentTree(accessValues);
    }

    public List<Document> createdBetween(LocalDate start, LocalDate end) {
        return byDate.stream()
                .filter(document -> !document.createdOn().isBefore(start) && !document.createdOn().isAfter(end))
                .toList();
    }

    public int accessCountBetweenDates(LocalDate start, LocalDate end) {
        int left = Math.max(0, dayIndex(start));
        int right = Math.min(dayIndex(end), dayIndex(byDate.get(byDate.size() - 1).createdOn()));
        return usageTotals.rangeSum(left, right);
    }

    public int accessCountForCatalogPositions(int left, int right) {
        return accessFrequency.rangeSum(left, right);
    }

    private int dayIndex(LocalDate date) {
        return (int) ChronoUnit.DAYS.between(baseDate, date);
    }
}
