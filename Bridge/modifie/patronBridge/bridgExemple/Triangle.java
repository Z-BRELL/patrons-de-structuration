package patronBridge.bridgExemple;

public class Triangle extends Forme {

    Triangle(Couleur color) {
        super(color);
    }

    public void colorier() {
        System.out.print("Triangle filled with ");
        couleur.RemplirCouleur();
        }


}
