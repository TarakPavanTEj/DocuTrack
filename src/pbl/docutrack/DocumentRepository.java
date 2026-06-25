package pbl.docutrack;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DocumentRepository {
    private final Map<Integer, Document> documents = new LinkedHashMap<>();

    public void save(Document document) {
        documents.put(document.id(), document);
    }

    public Optional<Document> findById(int id) {
        return Optional.ofNullable(documents.get(id));
    }

    public boolean deleteById(int id) {
        return documents.remove(id) != null;
    }

    public List<Document> findAll() {
        return new ArrayList<>(documents.values());
    }

    public int count() {
        return documents.size();
    }

    public List<Document> findByOwner(String owner) {
        return documents.values().stream()
                .filter(document -> document.owner().equalsIgnoreCase(owner))
                .sorted(Comparator.comparingInt(Document::id))
                .toList();
    }

    public Optional<Document> maxById() {
        return documents.values().stream().max(Comparator.comparingInt(Document::id));
    }

    public Optional<Document> minById() {
        return documents.values().stream().min(Comparator.comparingInt(Document::id));
    }

    public List<Document> findCreatedBetween(LocalDate start, LocalDate end) {
        return documents.values().stream()
                .filter(document -> !document.createdOn().isBefore(start) && !document.createdOn().isAfter(end))
                .sorted(Comparator.comparing(Document::createdOn))
                .toList();
    }
}
