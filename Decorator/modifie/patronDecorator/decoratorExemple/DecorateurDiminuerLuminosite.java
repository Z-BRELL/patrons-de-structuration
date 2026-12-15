package patronDecorator.decoratorExemple;

public class DecorateurDiminuerLuminosite extends DecorateurFenetre {

    public DecorateurDiminuerLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    public void dessiner() {
        super.dessiner();
        diminuerLuminosite();
    }

    public void decrire() {
        super.decrire();
        System.out.println("   + luminosité diminuée");
    }

    public void diminuerLuminosite() {
        System.out.println("   Diminution de la luminosité");
    }
}
