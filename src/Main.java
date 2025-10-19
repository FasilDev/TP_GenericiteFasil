import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        //Liste des médias disponibles
        List<Media> mediadispo = new ArrayList<Media>();
        Media livre1 = new Livre("Dragon ball", 1984, "Akira Toriyama", 9000);
        Media livre2 = new Livre("Berserk", 1989, "Kentarō Miura", 9000);
        Media livre3 = new Livre("LivreTri1", 1989, "Fasil M", 20);
        Media cd1 = new CD("TitreCD1", 2000, "ArtistAno", 37);
        Media cd2 = new CD("TitreCD2", 2012, "ArtistAno2", 27);
        Media cd3 = new CD("CDTri3", 2012, "Fasil MM", 28);

        mediadispo.add(livre1);
        mediadispo.add(livre2);
        mediadispo.add(livre3);
        mediadispo.add(cd1);
        mediadispo.add(cd2);
        mediadispo.add(cd3);

        //Stock des membres
        Set<Membre> membres = new HashSet<>();
        Membre fasil = new Membre("fasil", 1);
        Membre lisaf = new Membre("lisaf", 2);
        membres.add(fasil);
        membres.add(lisaf);

        //Association des membres à leurs emprunts
        Map<Membre, List<Media>> emprunts = new HashMap<>();

        //Emprunts
        fasil.emprunterMedia(livre1);
        fasil.emprunterMedia(livre2);
        fasil.emprunterMedia(cd3);
        lisaf.emprunterMedia(cd1);
        lisaf.emprunterMedia(livre3);
        lisaf.emprunterMedia(livre1);

        emprunts.put(fasil, fasil.getMediasEmpruntes());
        emprunts.put(lisaf, lisaf.getMediasEmpruntes());

        //Affichages
        System.out.println("=== Membres ===");
        for (Membre m : membres) {
            System.out.println(m);
        }

        System.out.println("\n=== Catalogue ===");
        for (Media m : mediadispo) {
            System.out.println(m + " → " + m.getDescription());
        }

        System.out.println("\n=== Emprunts ===");
        for (Map.Entry<Membre, List<Media>> e : emprunts.entrySet()) {
            System.out.println(e.getKey() + " a emprunté :");
            for (Media m : e.getValue()) {
                System.out.println("  - " + m.getTitre());
            }
        }

        //Test méthodes génériques:

        //AfficherListe
        System.out.println("Liste des médias disponibles :");
        Utils.afficherListe(mediadispo);

        //filtre : médias publiés après 2010:
        System.out.println("\nListe des médias publiés après 2010:");
        List<Media> mediasAfter10 = Utils.filtrer(mediadispo, m -> m.getAnneePublication() > 2010);
        Utils.afficherListe(mediasAfter10);

        //filtre : membres dont le nom commence par "l"
        System.out.println("\nMembres dont le nom commence par 'l' :");
        List<Membre> membresCommencentParl = Utils.filtrer(new ArrayList<>(membres), m -> m.getNom().startsWith("l"));
        Utils.afficherListe(membresCommencentParl);

        // Tri et comparateurs

        //Avant le tri
        System.out.println("\nAvant tri (ordre d'ajout) :");
        Utils.afficherListe(mediadispo);

        //Tri de tous les médias (année ↓ puis titre)
        Collections.sort(mediadispo, Comparateur.mediaComparator);

        System.out.println("\nAprès tri par année décroissante puis titre :");
        Utils.afficherListe(mediadispo);

        //Tri spécifique des livres (par auteur puis titre)
        List<Livre> livres = new ArrayList<>();
        for (Media m : mediadispo) {
            if (m instanceof Livre) {
                livres.add((Livre) m);
            }
        }

        Collections.sort(livres, Comparateur.livreComparator);

        System.out.println("\nLivres triés par auteur, puis titre :");
        Utils.afficherListe(livres);

        //Test Méthode générique2:
        System.out.println("\n=== Test copierCollection ===");
        List<Media> copieMedias = new ArrayList<>();
        Utils.copierCollection(mediadispo, copieMedias);
        System.out.println("Contenu copié :");
        Utils.afficherListe(copieMedias);

        //Récupérer tous les médias empruntés (sans doublons)
        Set<Media> mediasEmpruntes = new HashSet<>();

        for (Map.Entry<Membre, List<Media>> e : emprunts.entrySet()) {
            mediasEmpruntes.addAll(e.getValue()); // ajoute tous les médias empruntés par chaque membre
        }

        System.out.println("\nMédias empruntés (sans doublons) :");
        Utils.afficherListe(new ArrayList<>(mediasEmpruntes));

        //Filtrer uniquement les livres parmi les médias disponibles
        System.out.println("\nMédias de type Livre :");
        List<Media> livresSeulement = Utils.filtrer(mediadispo, m -> m instanceof Livre);
        Utils.afficherListe(livresSeulement);
    }
}