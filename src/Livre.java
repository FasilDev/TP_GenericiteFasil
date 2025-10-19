public class Livre extends Media { //La classe Livre hérite de Média
    private String auteur;
    private int nbPages;

    // Constructeur paramétré (titre, anneePublication, auteur, nbPages)
    public Livre(String titre, int anneePublication, String auteur, int nbPages) {
        this.setTitre(titre);
        this.setAnneePublication(anneePublication);
        this.auteur = auteur;
        this.nbPages = nbPages;
    }

    public String getAuteur() {
        return auteur;
    }

    // Redéfinition de getDescription()
    @Override
    public String getDescription() {
        return "Livre de " + auteur + ", " + nbPages + " pages.";
    }
}


