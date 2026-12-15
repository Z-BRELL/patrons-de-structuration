package patronDecorator.decoratorExemple;

public class DecorateurAugmenterLuminosite extends DecorateurFenetre {

    public DecorateurAugmenterLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    public void dessiner() {
        super.dessiner();
        augmenterLuminosite();
    }

    public void decrire() {
        super.decrire();
        System.out.println("   + luminosité augmentée");
    }

    public void augmenterLuminosite() {
        System.out.println("   Augmentation de la luminosité");
    }
}
