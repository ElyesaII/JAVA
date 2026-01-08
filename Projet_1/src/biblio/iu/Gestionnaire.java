package biblio.iu;

import biblio.om.*;
import java.util.Date;
import java.util.Vector;

public class Gestionnaire {
    private Vector tampon;
    
    public Gestionnaire() {
        tampon = new Vector();
    }
    
    public static void main(String argv[]) {
        Gestionnaire gest = new Gestionnaire();
        System.out.println("\n===== SCENARIO 1 ==== \n");
        gest.scenario1();
        System.out.println("\n===== SCENARIO 2 ==== \n");
        gest.scenario2();
    }
    
    private void scenario1() {
        System.out.println("=== Creation des documents et stockage dans un Vector ====\n");
        
        // Création des documents
        Periodique p1 = new Periodique("Le Monde Hebdo", 150, Parameters.bimensuel);
        tampon.add(p1);
        
        Livre l1 = new Livre("Java 1.8", 786, "Laura Lemay", "SM");
        tampon.add(l1);
        
        // Clonage des livres
        try {
            Livre l2 = (Livre) l1.clone();
            tampon.add(l2);
            
            Livre l3 = (Livre) l1.clone();
            tampon.add(l3);
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        
        Livre l4 = new Livre("Les Particules Elémentaires", 388, "Michel Houellebecq", "Flammarion");
        tampon.add(l4);
        
        Livre l5 = new Livre("L'Alchimiste", 189, "Paulo Coelho", "Poche");
        tampon.add(l5);
        
        // Création des périodiques MS Magazine
        for (int i = 1; i <= Parameters.numberOfMSDNIssue; i++) {
            Periodique p = new Periodique("MS Magazine #" + i, 140, Parameters.mensuel);
            tampon.add(p);
        }
        
        // Affichage
        System.out.println("---> nombre de documents crees : " + tampon.size() + "\n");
        for (Object obj : tampon) {
            System.out.println(new Date() + " ---> " + obj.toString());
        }
    }
    
    private void scenario2() {
        System.out.println("=== Creation de la bibliotheque ====\n");
        System.out.println("--> nom : Bibliotheque Locale");
        Bibliotheque biblio = new Bibliotheque("Bibliotheque Locale");
        
        System.out.println("--> ajout des documents à la bibliotheque dans l'ordre inverse de Vector");
        for (int i = tampon.size() - 1; i >= 0; i--) {
            biblio.addDocument((Document) tampon.get(i));
        }
        
        System.out.println("--> liberation du vector");
        tampon.clear();
        
        System.out.println("\n=== Affichage du contenu de la Bibliotheque ====\n");
        Document[] docs = biblio.getDocuments();
        for (int i = 0; i < biblio.getNumberOfDocuments(); i++) {
            System.out.println("--> Inventaire n°" + biblio.getInventoryNb(docs[i]) + 
                             " * " + docs[i].toString());
        }
    }
}