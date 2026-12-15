package patronDecorator.decoratorExemple;

public abstract class DecorateurFenetre implements Fenetre {
    protected Fenetre fenetreDecoree;

    public DecorateurFenetre(Fenetre fenetre) {
        this.fenetreDecoree = fenetre;
    }

    public void dessiner() {
        fenetreDecoree.dessiner();
    }

    public void decrire() {
        fenetreDecoree.decrire();
    }
}
