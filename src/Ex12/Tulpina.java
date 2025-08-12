package Ex12;

public class Tulpina extends Floare{
    double lungimeTulpina;


    public Tulpina( double lungimeTulpina) {
        super((int) lungimeTulpina);
    }

    @Override
    public void actiune() {
        System.out.println("Lungimea tulpinii este: " + lungimeTulpina);
    }
}
