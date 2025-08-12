package Nr8;

public class Cristinel extends Fabrica{

    public Cristinel(String nume1, String nume2, String nume3) {
        super(nume1, nume2, nume3);
    }

    @Override
    public void deplasare() {
        System.out.println("Pufuletele Cristinel se deplaseaza catre: " + nume1 + "," + nume2 + "," + nume3);
    }

}
