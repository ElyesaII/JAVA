package biblio.om;

import java.time.LocalDate;

public class Pret {
    private Document document;
    private Adherent adherent;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;

    // Durée du prêt en jours (constante)
    private static final int DUREE_PRET_JOURS = 14;

    public Pret(Document document, Adherent adherent) {
        this.document = document;
        this.adherent = adherent;
        this.dateEmprunt = LocalDate.now();
        // Calcul automatique de la date de retour
        this.dateRetourPrevue = this.dateEmprunt.plusDays(DUREE_PRET_JOURS);
    }

    public Document getDocument() {
        return document;
    }

    public Adherent getAdherent() {
        return adherent;
    }
    
    public boolean isEnRetard() {
        return LocalDate.now().isAfter(dateRetourPrevue);
    }

    @Override
    public String toString() {
        return "PRET: " + adherent.getNomComplet() + " a emprunté '" + 
               document.getTitre() + "' (Retour prévu le : " + dateRetourPrevue + ")";
    }
}