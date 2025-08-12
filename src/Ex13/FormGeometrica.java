package Ex13;

public abstract class FormGeometrica {


    public static Forma forma;

    public FormGeometrica(String culoare) {
    }

    public String getCuloare() {


        interface Forma {
            double getArie();

            String getTip();
        }

        abstract class FormaGeometrica implements Forma {
            protected String culoare;

            public FormaGeometrica(String culoare) {
                this.culoare = culoare;
            }

            @Override
            public String getTip() {
                return "Forma Geometrica";
            }

            public String getCuloare() {
                return culoare;
            }
        }
        return "";
    }

    public abstract double getArie();

    public abstract String getTip();
}