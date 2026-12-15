package patronDecorator.decoratorExemple;

public class Client {
    public static void main(String[] args) {
        // fenêtre simple
        Fenetre a = new FenetreSimple();

        // a décorée avec un curseur vertical
        Fenetre b = new DecorateurCurseurVertical(a);

        // b décorée en plus avec un curseur horizontal
        Fenetre c = new DecorateurCurseurHorizontal(b);

        System.out.println("--- Fenêtre simple");
        a.dessiner();
        a.decrire();

        System.out.println("--- Fenêtre avec curseur vertical");
        b.dessiner();
        b.decrire();

        System.out.println("--- Fenêtre avec curseurs vertical et horizontal");
        c.dessiner();
        c.decrire();
    }
}
