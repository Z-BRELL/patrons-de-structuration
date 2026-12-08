package patronsAdapter.exemple;

public class Trapeze {
    public float petiteBase;
    public float grandeBase;
    public float hauteur;
    public float coteGauche;
    public float coteDroit;
    public Trapeze(float petiteBase, float grandeBase, float hauteur, float coteGauche, float coteDroit) {

        this.petiteBase = petiteBase;
        this.grandeBase = grandeBase;
        this.hauteur = hauteur;
        this.coteGauche = coteGauche;
        this.coteDroit = coteDroit;
    }

    public float Aire() {
        return (petiteBase+grandeBase)*hauteur/2;
    }
    public float périmètre() {
        return petiteBase+grandeBase+coteGauche+coteDroit;
    }

}
