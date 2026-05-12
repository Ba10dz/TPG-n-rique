
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Créer une liste de cercles
        List<Cercle> cercles = new ArrayList<>();
        cercles.add(new Cercle(2.0));
        cercles.add(new Cercle(3.0));

        // Utiliser GeometrieUtils.afficherSurfaces
        System.out.println("Affichage des surfaces :");
        GeometrieUtils.afficherSurfaces(cercles);

        // Utiliser GeometrieUtils.sommerSurfaces
        double somme = GeometrieUtils.sommerSurfaces(cercles);
        System.out.println("Somme des surfaces : " + somme);

        // Utiliser GeometrieUtils.remplirCercles
        List<Forme> formes = new ArrayList<>();
        GeometrieUtils.remplirCercles(formes, 2);
        System.out.println("Après remplissage, nombre de formes : " + formes.size());


        // Utiliser GeometrieUtils.copier
        List<Cercle> source = new ArrayList<>();
        source.add(new Cercle(4.0));
        List<Forme> destination = new ArrayList<>();
        GeometrieUtils.copier(source, destination);
        System.out.println("Après copie, nombre de formes dans destination : " + destination.size());
        GeometrieUtils.afficherSurfaces(destination);
    }
}
