package Nr8;

public class Cristinuta extends Fabrica{

    public Cristinuta(String nume1, String nume2, String nume3) {
        super(nume1, nume2, nume3);
    }
    @Override
    public void deplasare() {
        System.out.println("Pufuletele Cristinuta se deplaseaza catre: " + nume1 + "," + nume2 + "," + nume3);
    }
}
