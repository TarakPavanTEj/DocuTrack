package pbl.docutrack;

import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Document {
    private final int id;
    private final String title;
    private final String owner;
    private final String fileType;
    private final LocalDate createdOn;
    private final int sizeKb;
    private final int accessCount;
    private final int backupSizeMb;
    private final Set<Integer> references;

    public Document(int id, String title, String owner, String fileType, LocalDate createdOn,
                    int sizeKb, int accessCount, int backupSizeMb, Set<Integer> references) {
        this.id = id;
        this.title = Objects.requireNonNull(title);
        this.owner = Objects.requireNonNull(owner);
        this.fileType = Objects.requireNonNull(fileType);
        this.createdOn = Objects.requireNonNull(createdOn);
        this.sizeKb = sizeKb;
        this.accessCount = accessCount;
        this.backupSizeMb = backupSizeMb;
        this.references = new LinkedHashSet<>(Objects.requireNonNull(references));
    }

    public int id() {
        return id;
    }

    public String title() {
        return title;
    }

    public String owner() {
        return owner;
    }

    public String fileType() {
        return fileType;
    }

    public LocalDate createdOn() {
        return createdOn;
    }

    public int sizeKb() {
        return sizeKb;
    }

    public int accessCount() {
        return accessCount;
    }

    public int backupSizeMb() {
        return backupSizeMb;
    }

    public Set<Integer> references() {
        return Collections.unmodifiableSet(references);
    }

    @Override
    public String toString() {
        return "%03d | %-24s | %-6s | %s | access=%d".formatted(id, title, fileType, createdOn, accessCount);
    }
}
