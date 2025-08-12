public class Ex5 {
    public static void main(String[] args) {
        int[] numere = {12, 4, 8, 3, 63,100};
        int suma = calculeazaSuma(numere);
        System.out.println("Suma elementelor: " + suma);
    }

    public static int calculeazaSuma(int[] tablou) {
        int suma = 0;
        for (int numar : tablou) {
            suma += numar;
        }
        return suma;
    }
    }

