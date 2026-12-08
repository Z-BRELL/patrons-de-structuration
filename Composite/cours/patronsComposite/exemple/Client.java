package patronsComposite.exemple;

public class Client {

    public static void main(String[] args) {
        Section rapport = new Section("Rapport", "Introduction");
        Section chapitre1 = new Section("Chapitre 1", "Presentation");
        Paragraphe p1 = new Paragraphe("Paragraphe 1", "Texte du premier paragraphe");
        Paragraphe p2 = new Paragraphe("Paragraphe 2", "Texte du second paragraphe");

        chapitre1.ajout(p1);
        chapitre1.ajout(p2);
        rapport.ajout(chapitre1);

        System.out.println("Longueur du paragraphe 1 : " + p1.longueur());
        System.out.println("Longueur du chapitre 1 : " + chapitre1.longueur());
        System.out.println("Longueur du rapport : " + rapport.longueur());

        chapitre1.retrait(0);
        System.out.println("Longueur du rapport apres retrait du paragraphe 1 : " + rapport.longueur());
    }
}
