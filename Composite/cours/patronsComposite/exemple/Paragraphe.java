package patronsComposite.exemple;

public class Paragraphe extends Texte {

    public Paragraphe(String titre, String préambule) {
        super(titre, préambule);
    }

    public int longueur() {
        return getTitre().length() + getPréambule().length();
    }
}
