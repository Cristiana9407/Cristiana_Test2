package Ex13;

public class Dreptunghi extends FormGeometrica{

    private double latime;
    private double inaltime;

    public Dreptunghi(double latime, double inaltime, String culoare) {
        super(culoare);
        this.latime = latime;
        this.inaltime = inaltime;
    }

    @Override
    public double getArie() {
        return latime * inaltime;
    }

    @Override
    public String getTip() {
        return "Dreptunghi";
    }
}

