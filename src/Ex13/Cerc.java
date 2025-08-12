package Ex13;

public class Cerc extends FormGeometrica {
    private double raza;

    public Cerc(double raza, String culoare) {
        super(culoare);
        this.raza = raza;
    }

    @Override
    public double getArie() {
        return Math.PI * raza * raza;
    }

    @Override
    public String getTip() {
        return "Cerc";
    }
}

