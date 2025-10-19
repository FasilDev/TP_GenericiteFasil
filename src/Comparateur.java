import java.util.Comparator;

public class Comparateur {

    //Comparateur général : tous les Media (Livre + CD)
    // Trie par année décroissante, puis par titre alphabétique si même année
    public static Comparator<Media> mediaComparator = new Comparator<Media>() {
        @Override
        public int compare(Media m1, Media m2) {
            int cmpAnnee = Integer.compare(m2.getAnneePublication(), m1.getAnneePublication());
            if (cmpAnnee != 0) {
                return cmpAnnee;
            }
            return m1.getTitre().compareToIgnoreCase(m2.getTitre());
        }
    };

    //Comparateur spécifique : uniquement pour Livre
    // Trie par auteur alphabétique, puis par titre alphabétique
    public static Comparator<Livre> livreComparator = new Comparator<Livre>() {
        @Override
        public int compare(Livre l1, Livre l2) {
            int cmpAuteur = l1.getAuteur().compareToIgnoreCase(l2.getAuteur());
            if (cmpAuteur != 0) {
                return cmpAuteur;
            }
            return l1.getTitre().compareToIgnoreCase(l2.getTitre());
        }
    };
}