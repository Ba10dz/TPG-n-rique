import java.util.List;

public class Stats<T extends Number> {
    private List<T> valeurs;

    public Stats(List<T> valeurs) { this.valeurs = valeurs; }

    public double moyenne() {
        double sum = 0;
        for (T n : valeurs) sum += n.doubleValue();
        return sum / valeurs.size();
    }

    public static <T extends Number> double somme(List<T> liste) {
        double s = 0;
        for (T n : liste) s += n.doubleValue();
        return s;
    }
}