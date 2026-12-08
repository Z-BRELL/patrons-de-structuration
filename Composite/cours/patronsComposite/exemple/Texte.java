package patronsComposite.exemple;

public abstract class Texte {
    private String titre;
    private String préambule;

    public Texte(String titre, String préambule) {
        this.titre = titre;
        this.préambule = préambule;
    }

    public String getTitre() { return titre; }
    public String getPréambule() { return préambule; }

    public abstract int longueur();

    // Comportement par défaut : un texte simple ne peut pas avoir de sous-parties
    public void ajout(Texte txt) {
        throw new UnsupportedOperationException();
    }

    public void retrait(int index) {
        throw new UnsupportedOperationException();
    }
}
