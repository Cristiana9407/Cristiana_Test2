public class Ex1 {

    public static void main(String[] args) {
        byte byteA     = 52;
        short shortA   = byteA;

        int intB       = 15;
        double doubleB = intB;

        long longC     = 25215558;
        int intC       = (int) longC;

        System.out.println("byte A: " + byteA);
        System.out.println("short A: " + shortA);


        System.out.println("int B: " + intB);
        System.out.println("double B: " + doubleB);


        System.out.println("long C: " + longC);
        System.out.println("int C: " + intC);
    }
}
