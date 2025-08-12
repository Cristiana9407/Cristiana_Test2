package Ex12;

public class Main {
    public static void main(String[] args) {

        Floare floare = new Floare("Alb",12);
        floare.culoareFloare = "Rosu";
        floare.lungimeTulpina = 22;
        System.out.println("Floarea are culoarea: " + floare.culoareFloare);
        System.out.println("Lungimea tulpinii: " + floare.lungimeTulpina);

    }
}
