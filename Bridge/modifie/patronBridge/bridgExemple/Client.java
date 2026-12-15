package patronBridge.bridgExemple;

public class Client {
    public static void main(String[] args) {
        // TODO Auto-generated method stub

        //rectangle de couleur rouge
        Forme s1=new Rectangle(new CouleurRouge());
        s1.colorier();

        //cercle de couleur rouge:
        Forme C1=new Cercle(new CouleurRouge());
        C1.colorier();

        //rectangle de couleur Bleu
        Forme s2=new Rectangle(new CouleurBleu());
        s2.colorier();

        //cercle de couleur Bleu
        Forme C2=new Cercle(new CouleurBleu());
        C2.colorier();
        //changement de couleur
        C1=C2;
        C1.colorier();

        //nouvelle figure : triangle de couleur rouge
        Forme t1=new Triangle(new CouleurRouge());
        t1.colorier();

        //nouvelle couleur : triangle de couleur Vert
        Forme t2=new Triangle(new CouleurVert());
        t2.colorier();

        //nouvelle couleur avec les anciennes figures
        Forme s3=new Rectangle(new CouleurVert());
        s3.colorier();
        Forme C3=new Cercle(new CouleurVert());
        C3.colorier();
    }
}
