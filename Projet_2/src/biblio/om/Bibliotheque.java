package biblio.om;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bibliotheque {
    private String nom;
    
    // Listes de données
    private List<Document> documents;
    private List<Adherent> adherents;
    private List<Pret> prets;

    public Bibliotheque(String nom) {
        this.nom = nom;
        this.documents = new ArrayList<>();
        this.adherents = new ArrayList<>();
        this.prets = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    // ==========================================
    // PARTIE GESTION DES DOCUMENTS (SCENARIO 2)
    // ==========================================

    public void addDocument(Document document) {
        documents.add(document);
        int newInventoryNumber = Parameters.startIndexForInventory + documents.size();
        document.setNumberOfInventory(newInventoryNumber);
    }

    public boolean removeDocument(Document doc) {
        // On ne peut pas supprimer un document s'il est emprunté !
        if (estEmprunte(doc)) {
            System.out.println("ERREUR : Impossible de supprimer '" + doc.getTitre() + "' car il est emprunté.");
            return false;
        }
        return documents.remove(doc);
    }

    public List<Document> getDocuments() {
        Collections.sort(documents); // Tri automatique
        return documents;
    }

    public int getNumberOfDocuments() {
        return documents.size();
    }

    public List<Document> searchByTitle(String keyword) {
        List<Document> results = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getTitre().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(doc);
            }
        }
        return results;
    }

    // ==========================================
    // PARTIE GESTION DES EMPRUNTS (SCENARIO 3)
    // ==========================================

    public void addAdherent(Adherent adherent) {
        adherents.add(adherent);
    }

    public void emprunter(Adherent adherent, Document document) throws Exception {
        if (estEmprunte(document)) {
            throw new Exception("Le document '" + document.getTitre() + "' est déjà sorti.");
        }
        Pret p = new Pret(document, adherent);
        prets.add(p);
        System.out.println("SUCCES : " + p.toString());
    }

    public void rendre(Document document) {
        Pret pretATrouver = null;
        for (Pret p : prets) {
            if (p.getDocument().equals(document)) {
                pretATrouver = p;
                break;
            }
        }
        if (pretATrouver != null) {
            prets.remove(pretATrouver);
            System.out.println("RETOUR : Le document '" + document.getTitre() + "' a été rendu.");
        } else {
            System.out.println("ERREUR : Ce document n'est pas emprunté.");
        }
    }

    public boolean estEmprunte(Document doc) {
        for (Pret p : prets) {
            if (p.getDocument().equals(doc)) {
                return true;
            }
        }
        return false;
    }

    public void afficherPrets() {
        System.out.println("\n--- Etat des prêts ---");
        if(prets.isEmpty()) System.out.println("Aucun prêt en cours.");
        for(Pret p : prets) System.out.println(p);
    }
}