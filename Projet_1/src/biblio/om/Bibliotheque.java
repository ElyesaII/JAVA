package biblio.om;

public class Bibliotheque {
    private String nom = "";
    private int nDocuments = 0;
    private Document[] documents;

    public Bibliotheque(String nom) {
        this.nom = nom;
        this.documents = new Document[Parameters.biblioCapacity];
    }

    public int getNumberOfDocuments() {
        return nDocuments;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Document[] getDocuments() {
        return documents;
    }

    public void addDocument(Document document) {
        if (nDocuments < Parameters.biblioCapacity) {
            documents[nDocuments] = document;
            document.setNumberOfInventory(Parameters.startIndexForInventory + nDocuments + 1);
            nDocuments++;
        }
    }

    public int getInventoryNb(Document document) {
        return document.getNumberOfInventory();
    }
}