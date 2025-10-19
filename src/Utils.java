import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.Collection;

public class Utils {
    //Méthode générique : affiche chaque élément d'une liste
    public static <T> void afficherListe(List<T> liste) {
        for (T element : liste) {
            System.out.println(element.toString());
        }
    }

    // Filtre une liste selon le prédicat
    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> resultat = new ArrayList<>();
        for (T element : liste) {
            if (critere.test(element)) { // le prédicat renvoie true ou false
                resultat.add(element);
            }
        }
        return resultat;
    }

    //Méthode générique pour copier une collection vers une autre
    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        for (T element : source) {
            destination.add(element);
        }
    }
}
