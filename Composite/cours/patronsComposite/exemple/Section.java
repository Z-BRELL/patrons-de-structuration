package patronsComposite.exemple;

import java.util.ArrayList;
import java.util.List;

public class Section extends Texte {
    protected List<Texte> sousSection = new ArrayList<Texte>();

    public Section(String titre, String préambule) {
        super(titre, préambule);
    }

    public int longueur() {
        int total = getTitre().length() + getPréambule().length();
        for (Texte t : sousSection) {
            total += t.longueur();
        }
        return total;
    }

    public void ajout(Texte txt) {
        sousSection.add(txt);
    }

    public void retrait(int index) {
        sousSection.remove(index);
    }
}
