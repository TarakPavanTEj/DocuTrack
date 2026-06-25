package pbl.docutrack.modules.Sortest_path_module;

import pbl.docutrack.Document;
import pbl.docutrack.DocuTrackSeeder;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortingModule {
    public List<Document> loadDocumentsFromMongo() {
        return DocuTrackSeeder.seed().findAll();
    }

    public List<Document> mergeSortByTitle(List<Document> documents) {
        if (documents.size() <= 1) {
            return new ArrayList<>(documents);
        }
        int middle = documents.size() / 2;
        return merge(mergeSortByTitle(documents.subList(0, middle)), mergeSortByTitle(documents.subList(middle, documents.size())));
    }

    public List<Document> quickSortByAccessCount(List<Document> documents) {
        List<Document> copy = new ArrayList<>(documents);
        quickSort(copy, 0, copy.size() - 1);
        return copy;
    }

    public List<Document> heapSortByAccessCountDescending(List<Document> documents) {
        List<Document> copy = new ArrayList<>(documents);
        copy.sort(Comparator.comparingInt(Document::accessCount).reversed());
        return copy;
    }

    public List<Document> countingSortById(List<Document> documents) {
        int max = documents.stream().mapToInt(Document::id).max().orElse(0);
        Document[] buckets = new Document[max + 1];
        for (Document document : documents) {
            buckets[document.id()] = document;
        }
        List<Document> sorted = new ArrayList<>();
        for (Document document : buckets) {
            if (document != null) {
                sorted.add(document);
            }
        }
        return sorted;
    }

    private List<Document> merge(List<Document> left, List<Document> right) {
        List<Document> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).title().compareToIgnoreCase(right.get(j).title()) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));
        return result;
    }

    private void quickSort(List<Document> documents, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivot = partition(documents, low, high);
        quickSort(documents, low, pivot - 1);
        quickSort(documents, pivot + 1, high);
    }

    private int partition(List<Document> documents, int low, int high) {
        int pivot = documents.get(high).accessCount();
        int i = low;
        for (int j = low; j < high; j++) {
            if (documents.get(j).accessCount() <= pivot) {
                Document temp = documents.get(i);
                documents.set(i, documents.get(j));
                documents.set(j, temp);
                i++;
            }
        }
        Document temp = documents.get(i);
        documents.set(i, documents.get(high));
        documents.set(high, temp);
        return i;
    }
}
