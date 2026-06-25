package pbl.docutrack.modules.Tree_index_module;

import pbl.docutrack.Document;

import java.util.List;

public class TreeIndexingModule {
    private final BinarySearchTree<Document> documentIdIndex = new BinarySearchTree<>();
    private final AvlTree<Document> balancedRepository = new AvlTree<>();

    public TreeIndexingModule(List<Document> documents) {
        for (Document document : documents) {
            documentIdIndex.insert(document.id(), document);
            balancedRepository.insert(document.id(), document);
        }
    }

    public boolean hasDocument(int id) {
        return documentIdIndex.contains(id);
    }

    public List<Document> sortedCatalog() {
        return balancedRepository.inOrder();
    }

    public int balancedHeight() {
        return balancedRepository.height();
    }

    public void removeFromIdIndex(int id) {
        documentIdIndex.delete(id);
    }
}
