package biblio.om;

import java.util.Date;

// Ajout de "implements Comparable<Document>"
public class Document implements Cloneable, Comparable<Document> {
    private static int docTotal = 0;
    private int numInv = -1;
    private String titre;
    private int pages;
    private Date creationDate;
    
    public Document(String titre, int pages) {
        this.titre = titre;
        this.pages = pages;
        this.creationDate = new Date();
        docTotal++;
    }
    
    // --- (Gardez les getters/setters pages, date, titre existants ici) ---
    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }
    public Date getCreationDate() { return creationDate; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    // --- (Gardez le clone et toString existants) ---
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
    public static int getNumberOfDocumentsCreated() {
        return docTotal;
    }
    
    protected void setNumberOfInventory(int nb) {
        this.numInv = nb;
    }
    
    protected int getNumberOfInventory() {
        return numInv;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": Titre = " + titre + " (" + pages + "p) [Inv:" + numInv + "]";
    }

    // NOUVEAU : Permet de trier les listes de documents par titre alphabétique
    @Override
    public int compareTo(Document other) {
        return this.titre.compareToIgnoreCase(other.getTitre());
    }
}