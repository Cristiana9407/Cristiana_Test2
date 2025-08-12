public class Ex6 {

    public static void main(String[] args) {
        String text = "astazi am avut o testare interesanta si cu multe peripetii";
        char caracter = 'm';

        int primaAparitie = text.indexOf(caracter);
        int ultimaAparitie = text.lastIndexOf(caracter);

        if (primaAparitie == -1) {
            System.out.println("Litera '" + caracter + "' nu apare in sir.");
        } else {
            System.out.println("Prima aparitie a literei '" + caracter + "': " + primaAparitie);
            System.out.println("Ultima aparitie a literei '" + caracter + "': " + ultimaAparitie);
        }
    }
}
