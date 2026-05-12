
import java.util.List;

public class GeometrieUtils {

    // 4.1 Wildcard non borné
    public static void afficherSurfaces(List<? extends Forme> formes) {
        for (Forme f : formes) {
            System.out.println(f.surface());
        }
    }

    // 4.2 Borne supérieure (Producer Extends)
    public static double sommerSurfaces(List<? extends Forme> formes) {
        double total = 0;
        for (Forme f : formes) total += f.surface();
        return total;
    }

    // 4.3 Borne inférieure (Consumer Super)
    public static void remplirCercles(List<? super Cercle> destination, int n) {
        for (int i = 0; i < n; i++) {
            destination.add(new Cercle(1.0));
        }
    }

    // 4.4 PECS : Copie générique
    public static <T extends Forme> void copier(List<? extends T> source, List<? super T> destination) {
        destination.addAll(source);
    }
}
