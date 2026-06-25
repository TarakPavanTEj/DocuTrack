package pbl.docutrack;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class DocuTrackApplication {
    private final DocumentRepository repository;
    private final Scanner scanner;

    public DocuTrackApplication() {
        repository = createRepository();
        scanner = new Scanner(System.in);
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter Choice: ");
            System.out.println();

            switch (choice) {
                case 1 -> addDocument();
                case 2 -> searchDocument();
                case 3 -> displayDocuments();
                case 4 -> deleteDocument();
                case 5 -> updateDocument();
                case 6 -> countDocuments();
                case 7 -> searchDocumentsByOwner();
                case 8 -> showMaximumDocumentId();
                case 9 -> showMinimumDocumentId();
                case 10 -> {
                    System.out.println("Exiting DocuTrack.");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter a number from 1 to 10.");
            }

            if (running) {
                System.out.println();
            }
        }
    }

    private void printMenu() {
        System.out.println("========== DOCUTRACK ==========");
        System.out.println("1. Add Document");
        System.out.println("2. Search Document");
        System.out.println("3. Display Documents");
        System.out.println("4. Delete Document");
        System.out.println("5. Update Document");
        System.out.println("6. Count Documents");
        System.out.println("7. Search Documents By Owner");
        System.out.println("8. Maximum Document ID");
        System.out.println("9. Minimum Document ID");
        System.out.println("10. Exit");
    }

    private DocumentRepository createRepository() {
        return DocuTrackSeeder.seed();
    }

    private void addDocument() {
        Document document = readDocumentDetails(-1);
        repository.save(document);
        System.out.println("Document added successfully.");
    }

    private void searchDocument() {
        int id = readInt("Enter Document ID: ");
        repository.findById(id).ifPresentOrElse(
                this::printDocumentDetails,
                () -> System.out.println("Document not found.")
        );
    }

    private void displayDocuments() {
        if (repository.findAll().isEmpty()) {
            System.out.println("No documents available.");
            return;
        }
        repository.findAll().forEach(this::printDocumentDetails);
    }

    private void deleteDocument() {
        int id = readInt("Enter Document ID: ");
        if (repository.deleteById(id)) {
            System.out.println("Document deleted successfully.");
        } else {
            System.out.println("Document not found.");
        }
    }

    private void updateDocument() {
        int id = readInt("Enter Document ID: ");
        if (repository.findById(id).isEmpty()) {
            System.out.println("Document not found.");
            return;
        }
        Document updatedDocument = readDocumentDetails(id);
        repository.save(updatedDocument);
        System.out.println("Document updated successfully.");
    }

    private void countDocuments() {
        System.out.println("Total Documents: " + repository.count());
    }

    private void searchDocumentsByOwner() {
        String owner = readText("Enter Owner Name: ");
        var documents = repository.findByOwner(owner);
        if (documents.isEmpty()) {
            System.out.println("No documents found for owner: " + owner);
            return;
        }
        documents.forEach(this::printDocumentDetails);
    }

    private void showMaximumDocumentId() {
        repository.maxById().ifPresentOrElse(
                document -> System.out.println("Maximum Document ID: " + document.id()),
                () -> System.out.println("No documents available.")
        );
    }

    private void showMinimumDocumentId() {
        repository.minById().ifPresentOrElse(
                document -> System.out.println("Minimum Document ID: " + document.id()),
                () -> System.out.println("No documents available.")
        );
    }

    private Document readDocumentDetails(int existingId) {
        int id = existingId > 0 ? existingId : readInt("Enter Document ID: ");
        String title = readText("Enter Title: ");
        String owner = readText("Enter Owner: ");
        String fileType = readText("Enter File Type: ");
        LocalDate createdOn = readDate("Enter Created Date (yyyy-mm-dd): ");
        int sizeKb = readInt("Enter Size KB: ");
        int accessCount = readInt("Enter Access Count: ");
        int backupSizeMb = readInt("Enter Backup Size MB: ");
        Set<Integer> references = readReferences("Enter Reference IDs separated by comma (blank for none): ");
        return new Document(id, title, owner, fileType, createdOn, sizeKb, accessCount, backupSizeMb, references);
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException exception) {
                System.out.println("Please enter a valid date in yyyy-mm-dd format.");
            }
        }
    }

    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private Set<Integer> readReferences(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        Set<Integer> references = new LinkedHashSet<>();
        if (input.isEmpty()) {
            return references;
        }

        Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .forEach(value -> {
                    try {
                        references.add(Integer.parseInt(value));
                    } catch (NumberFormatException exception) {
                        System.out.println("Skipping invalid reference ID: " + value);
                    }
                });
        return references;
    }

    private void printDocumentDetails(Document document) {
        System.out.println("ID: " + document.id());
        System.out.println("Title: " + document.title());
        System.out.println("Owner: " + document.owner());
        System.out.println("File Type: " + document.fileType());
        System.out.println("Created On: " + document.createdOn());
        System.out.println("Size KB: " + document.sizeKb());
        System.out.println("Access Count: " + document.accessCount());
        System.out.println("Backup Size MB: " + document.backupSizeMb());
        System.out.println("References: " + document.references());
        System.out.println();
    }
}
