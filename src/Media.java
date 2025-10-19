abstract class Media {
    //Champs privés
    private String titre;
    private int anneePublication;

    //Constructeur par défaut
    public Media() {
    }

    //Constructeur Paramétré avec titre et année de publication
    public Media(String titre, int anneePublication) {
        this.titre = titre;
        this.anneePublication = anneePublication;
    }

    //Méthodes
    public String getTitre() {
        return titre;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }

    public abstract String getDescription();

    @Override public String toString() {
        return getTitre() + " (" + getAnneePublication() + ")";
    }
}
