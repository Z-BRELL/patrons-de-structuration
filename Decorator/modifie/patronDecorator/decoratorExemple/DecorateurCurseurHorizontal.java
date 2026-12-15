package patronDecorator.decoratorExemple;

public class DecorateurCurseurHorizontal extends DecorateurFenetre {

    public DecorateurCurseurHorizontal(Fenetre fenetre) {
        super(fenetre);
    }

    public void dessiner() {
        super.dessiner();
        dessinerCurseurHorizontal();
    }

    public void decrire() {
        super.decrire();
        System.out.println("   + curseur de défilement horizontal");
    }

    public void dessinerCurseurHorizontal() {
        System.out.println("   Dessin du curseur de défilement horizontal");
    }
}
