public class MainPaire {
    public static void main(String[] args) {
        Paire<String, Integer> p1 = new Paire<>("Alice", 42);
        System.out.println(p1);

        Paire<Integer, String> p1Inv = Paire.inverser(p1);
        System.out.println(p1Inv);

        Paire<Double, Boolean> p2 = new Paire<>(3.14, true);
        System.out.println(p2.getPremier().getClass().getSimpleName());
        System.out.println(p2.getSecond().getClass().getSimpleName());
    }
}