package gestionFichiers;

public abstract class Element {
    protected String nom;
    protected String type;

    public Element(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public String getNom() { return nom; }
    public String getType() { return type; }

    // Opération commune à tous les éléments (feuilles et composites)
    public abstract void decrire();

    // Opérations de gestion : par défaut non supportées (cas des fichiers)
    public void ajouter(Element e) {
        throw new UnsupportedOperationException(nom + " est un fichier : impossible d ajouter un élément");
    }

    public void supprimer(Element e) {
        throw new UnsupportedOperationException(nom + " est un fichier : impossible de supprimer un élément");
    }

    public Element getElement(int i) {
        throw new UnsupportedOperationException(nom + " est un fichier : pas d éléments à obtenir");
    }
}
