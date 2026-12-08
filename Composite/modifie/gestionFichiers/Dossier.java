package gestionFichiers;

import java.util.ArrayList;
import java.util.List;

public class Dossier extends Element {
    private List<Element> elements = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "dossier");
    }

    @Override
    public void decrire() {
        decrire("");
    }

    // Affichage récursif avec indentation selon la profondeur
    private void decrire(String indent) {
        System.out.println(indent + nom + " (" + type + ")");
        for (Element e : elements) {
            if (e instanceof Dossier) {
                ((Dossier) e).decrire(indent + "    ");
            } else {
                System.out.print(indent + "    ");
                e.decrire();
            }
        }
    }

    @Override
    public void ajouter(Element e) {
        elements.add(e);
    }

    @Override
    public void supprimer(Element e) {
        elements.remove(e);
    }

    @Override
    public Element getElement(int i) {
        return elements.get(i);
    }
}
