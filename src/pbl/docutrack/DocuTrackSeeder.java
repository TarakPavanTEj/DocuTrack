package pbl.docutrack;

import java.time.LocalDate;
import java.util.Set;

public final class DocuTrackSeeder {
    private DocuTrackSeeder() {
    }

    public static DocumentRepository seed() {
        DocumentRepository repository = new DocumentRepository();
        seed(repository);
        return repository;
    }

    public static void seed(DocumentRepository repository) {
        repository.save(new Document(42, "Security Policy", "Asha", "PDF", LocalDate.of(2026, 1, 8), 420, 88, 19, Set.of(77, 115)));
        repository.save(new Document(17, "Budget Forecast", "Ravi", "XLSX", LocalDate.of(2026, 1, 16), 860, 121, 31, Set.of(42, 101)));
        repository.save(new Document(77, "Architecture Notes", "Mina", "DOCX", LocalDate.of(2026, 2, 2), 530, 64, 22, Set.of(64)));
        repository.save(new Document(115, "Audit Evidence", "Irfan", "PDF", LocalDate.of(2026, 2, 18), 390, 146, 15, Set.of(17, 64)));
        repository.save(new Document(64, "Client Contract", "Asha", "PDF", LocalDate.of(2026, 3, 3), 610, 75, 26, Set.of(101)));
        repository.save(new Document(101, "Release Checklist", "Neha", "TXT", LocalDate.of(2026, 3, 21), 210, 49, 8, Set.of(42)));
        repository.save(new Document(9, "Incident Report", "Ravi", "DOCX", LocalDate.of(2026, 4, 5), 740, 93, 28, Set.of(115)));
        repository.save(new Document(133, "Data Retention Plan", "Mina", "PDF", LocalDate.of(2026, 4, 28), 510, 111, 24, Set.of(9, 42)));
    }
}
