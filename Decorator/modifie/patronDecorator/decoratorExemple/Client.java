package patronDecorator.decoratorExemple;

public class Client {
    public static void main(String[] args) {
        // fenêtre simple
        Fenetre a = new FenetreSimple();

        // défilement vertical puis horizontal
        Fenetre b = new DecorateurCurseurVertical(a);
        Fenetre c = new DecorateurCurseurHorizontal(b);

        // luminosité augmentée en plus
        Fenetre d = new DecorateurAugmenterLuminosite(c);

        // autre combinaison : fenêtre simple avec luminosité diminuée
        Fenetre e = new DecorateurDiminuerLuminosite(new FenetreSimple());

        System.out.println("--- Fenêtre avec curseurs vertical et horizontal");
        c.dessiner();
        c.decrire();

        System.out.println("--- Même fenêtre avec luminosité augmentée");
        d.dessiner();
        d.decrire();

        System.out.println("--- Fenêtre simple avec luminosité diminuée");
        e.dessiner();
        e.decrire();
    }
}
