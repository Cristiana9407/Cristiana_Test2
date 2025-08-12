package Ex12;

public class Petale extends Floare {
    int nrPetale;

    public Petale( int nrPetale) {
        super(nrPetale);
    }
    @Override
    public void actiune() {
        System.out.println("Floarea are: " + nrPetale + " petale.");
    }
}
