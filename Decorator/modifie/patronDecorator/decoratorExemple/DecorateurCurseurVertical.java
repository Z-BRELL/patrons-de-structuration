package patronDecorator.decoratorExemple;

public class DecorateurCurseurVertical extends DecorateurFenetre {

    public DecorateurCurseurVertical(Fenetre fenetre) {
        super(fenetre);
    }

    public void dessiner() {
        super.dessiner();
        dessinerCurseurVertical();
    }

    public void decrire() {
        super.decrire();
        System.out.println("   + curseur de défilement vertical");
    }

    public void dessinerCurseurVertical() {
        System.out.println("   Dessin du curseur de défilement vertical");
    }
}
