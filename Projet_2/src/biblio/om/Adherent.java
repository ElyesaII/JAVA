package biblio.om;

public class Adherent {
    private String nom;
    private String prenom;
    private int id;
    private static int compteurId = 1;

    public Adherent(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.id = compteurId++;
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    @Override
    public String toString() {
        return "Adherent [ID=" + id + "] " + getNomComplet();
    }
}