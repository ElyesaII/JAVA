package biblio.om;

public class Livre extends Document {
    private String auteur = "";
    private String editeur = "";
    private int numExemplaire = 0;

    public Livre(String titre, int pages, String auteur, String editeur) {
        super(titre, pages);
        this.auteur = auteur;
        this.editeur = editeur;
        this.numExemplaire = 1;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        Livre livreClone = (Livre) super.clone();
        livreClone.numExemplaire++;
        return livreClone;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getEditeur() {
        return editeur;
    }

    public void setEditeur(String editeur) {
        this.editeur = editeur;
    }

    @Override
    public String toString() {
        return super.toString() + " - Auteur = " + auteur + 
               " - Editeur = " + editeur + 
               " - Numéro Exemplaire = " + numExemplaire;
    }
}