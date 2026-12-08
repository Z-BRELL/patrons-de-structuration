package gestionFichiers;

public class Client {
    public static void main(String[] args) {
        Dossier racine = new Dossier("racine");
        Dossier documents = new Dossier("documents");
        Dossier archives = new Dossier("archives");
        Element notes = new FichierTXT("notes.txt");
        Element rapport = new FichierPDF("rapport.pdf");
        Element cv = new FichierPDF("cv.pdf");
        Element ancien = new FichierTXT("ancien.txt");

        racine.ajouter(notes);
        racine.ajouter(documents);
        documents.ajouter(rapport);
        documents.ajouter(cv);
        documents.ajouter(archives);
        archives.ajouter(ancien);

        System.out.println("--- Description de racine ---");
        racine.decrire();

        System.out.println("\n--- 2e élément de documents (indice 1) ---");
        documents.getElement(1).decrire();

        System.out.println("\n--- Suppression de cv.pdf de documents ---");
        documents.supprimer(cv);
        racine.decrire();

        System.out.println("\n--- Ajout dans un fichier ---");
        try {
            notes.ajouter(cv);
        } catch (UnsupportedOperationException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }
    }
}
