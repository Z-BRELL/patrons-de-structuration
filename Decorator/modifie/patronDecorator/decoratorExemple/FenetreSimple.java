package patronDecorator.decoratorExemple;

public class FenetreSimple implements Fenetre {

    public void dessiner() {
        System.out.println("Dessin d'une fenêtre simple avec son texte");
    }

    public void decrire() {
        System.out.println("Fenêtre simple");
    }
}
