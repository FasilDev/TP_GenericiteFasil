public class CD extends Media { //La classe CD hérite de Media
    private String artiste;
    private int duree;

    // Constructeur paramétré (titre, anneePublication, artiste, duree)
    public CD(String titre, int anneePublication, String artiste, int duree) {
        this.setTitre(titre);
        this.setAnneePublication(anneePublication);
        this.artiste = artiste;
        this.duree = duree;
    }

    // Redéfinition de getDescription()
    @Override
    public String getDescription() {
        return "CD de " + artiste + ", durée : " + duree + " min.";
    }
}