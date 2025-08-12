public class Ex9 {


    public static double calculeazaPerimetru(double latura) {
        return 4 * latura;
    }

    public static void main(String[] args) {
        int latura = 8;
        int perimetru = (int) calculeazaPerimetru(latura);
        System.out.println("Perimetrul patrulaterului este: " + perimetru + " cm");
    }
}
