package biblio.iu;

import biblio.om.*;
import java.util.ArrayList;
import java.util.List;

public class Gestionnaire {
    
    // On garde la bibliothèque comme attribut pour l'utiliser dans tous les scénarios
    private Bibliotheque biblio;

    public static void main(String argv[]) {
        Gestionnaire app = new Gestionnaire();
        
        System.out.println("\n********************************************");
        System.out.println("    LANCEMENT DU SCENARIO 2bis (Documents)    ");
        System.out.println("********************************************\n");
        app.executerScenario2();
        
        System.out.println("\n\n********************************************");
        System.out.println("    LANCEMENT DU SCENARIO 3 (Emprunts)     ");
        System.out.println("********************************************\n");
        app.executerScenario3();
    }
    
    /**
     * Partie 2 : Création, Remplissage, Tri, Recherche
     */
    private void executerScenario2() {
        // 1. Initialisation de la bibliothèque
        biblio = new Bibliotheque("Médiathèque Centrale");
        List<Document> tampon = new ArrayList<>();

        // 2. Création de documents variés
        Periodique p1 = new Periodique("Le Monde", 30, Frequence.QUOTIDIEN);
        Livre l1 = new Livre("Harry Potter", 300, "JK Rowling", "Gallimard");
        Livre l2 = new Livre("Java pour les nuls", 400, "Barry Burd", "Pour les nuls");
        
        tampon.add(p1);
        tampon.add(l1);
        tampon.add(l2);
        
        // Clonage pour avoir plus de volume
        try {
            tampon.add((Livre) l1.clone()); // Un 2ème Harry Potter
        } catch (CloneNotSupportedException e) { e.printStackTrace(); }

        // 3. Remplissage
        for (Document d : tampon) {
            biblio.addDocument(d);
        }

        // 4. Affichage (Test du Tri automatique)
        System.out.println(">>> Contenu de la bibliothèque (Trié par titre) :");
        for (Document d : biblio.getDocuments()) {
            System.out.println(d);
        }

        // 5. Test de Recherche
        System.out.println("\n>>> Recherche du mot 'Java' :");
        List<Document> resultats = biblio.searchByTitle("Java");
        if (resultats.isEmpty()) System.out.println("Aucun résultat.");
        else for(Document d : resultats) System.out.println("Trouvé : " + d);
    }

    /**
     * Partie 3 : Gestion des Adhérents et des Prêts
     * Utilise la bibliothèque remplie dans le scénario 2
     */
    private void executerScenario3() {
        // 1. Création des adhérents
        Adherent adh1 = new Adherent("Dupont", "Jean");
        Adherent adh2 = new Adherent("Connor", "Sarah");
        biblio.addAdherent(adh1);
        biblio.addAdherent(adh2);

        // Récupération de documents existants pour le test
        List<Document> docs = biblio.getDocuments();
        Document doc1 = docs.get(0); // Le premier de la liste
        Document doc2 = docs.get(1); // Le deuxième

        try {
            // 2. Tests d'emprunts
            System.out.println(">>> Début des emprunts :");
            biblio.emprunter(adh1, doc1);
            biblio.emprunter(adh2, doc2);

            // 3. Test de conflit (Sarah essaie de prendre le livre de Jean)
            System.out.println("\n>>> Test de conflit (Livre déjà pris) :");
            biblio.emprunter(adh2, doc1);

        } catch (Exception e) {
            System.out.println("ERREUR GEREE : " + e.getMessage());
        }

        // 4. Test de suppression impossible
        System.out.println("\n>>> Test suppression d'un livre emprunté :");
        boolean deleted = biblio.removeDocument(doc1);
        if(!deleted) System.out.println("La suppression a été bloquée correctement.");

        // 5. Retour
        System.out.println("\n>>> Retour de document :");
        biblio.rendre(doc1);
        
        // 6. Etat final
        biblio.afficherPrets();
    }
}