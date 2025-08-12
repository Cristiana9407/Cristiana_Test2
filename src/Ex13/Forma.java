package Ex13;

import static Ex13.Main.afiseazaDetaliiForma;

public class Forma {
    public Forma(double v, double v1, String albastru) {
    }

    public static void main(String[] args) {
        Forma cerc = new Forma(5.0, 2.5,"rosu");
        Forma dreptunghi = new Forma(8.0, 3.0, "albastru");

        afiseazaDetaliiForma(cerc);
        afiseazaDetaliiForma(dreptunghi);
    }

    public String getArie() {
        return "";
    }

    public String getTip() {
        return "";
    }

}
