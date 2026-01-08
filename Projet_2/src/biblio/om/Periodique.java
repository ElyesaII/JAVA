package biblio.om;

public class Periodique extends Document {
    private Frequence frequence; // Changement de String à Frequence

    public Periodique(String titre, int pages, Frequence frequence) {
        super(titre, pages);
        this.frequence = frequence;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneBiblioException("Clonage d'un périodique interdit");
    }

    public Frequence getFrequency() {
        return frequence;
    }

    public void setFrequency(Frequence frequence) {
        this.frequence = frequence;
    }

    @Override
    public String toString() {
        return super.toString() + " - Freq = " + frequence;
    }
}