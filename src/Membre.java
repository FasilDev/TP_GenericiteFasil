import java.util.ArrayList;
import java.util.List;

public class Membre {
    private String nom;
    private int id;
    private List<Media> mediasEmpruntes; // Liste des médias empruntés

    // Constructeur paramétré (nom, id)
    public Membre(String nom, int id) {
        this.nom = nom;
        this.id = id;
        this.mediasEmpruntes = new ArrayList<>(); // Initialisation de la liste
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public int getId() {
        return id;
    }

    // Méthode emprunterMedia
    public void emprunterMedia(Media media) {
        mediasEmpruntes.add(media);
    }

    public List<Media> getMediasEmpruntes() {
        return mediasEmpruntes;
    }

    // toString()
    @Override
    public String toString() {
        return "Membre {" + nom + ", " + id + "}";
    }
}
