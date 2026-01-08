package biblio.om;

public class Periodique extends Document {
    private String frequence;

    public Periodique(String titre, int pages, String frequence) {
        super(titre, pages);
        this.frequence = frequence;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneBiblioException("Clonage d'un périodique interdit");
    }

    public String getFrequency() {
        return frequence;
    }

    public void setFrequency(String frequence) {
        this.frequence = frequence;
    }

    @Override
    public String toString() {
        return super.toString() + " - Freq = " + frequence;
    }
}