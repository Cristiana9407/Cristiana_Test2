public class Ex7 {

    public static void main(String[] args) {
        String text = "  Programare Java   ";
        String textFaraSpatii = text.replaceAll("\\s+", " ");
        System.out.println(textFaraSpatii);

    }
    }
