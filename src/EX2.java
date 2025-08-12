import java.util.Scanner;

public class EX2 {
    public static void main(String[] args) {

        Scanner numar = new Scanner(System.in);
        System.out.println("Introduceti un numar: ");
        int num = numar.nextInt();

        if(num > 0){
            System.out.println("Numar pozitiv");

        } else  if (num < 0){
            System.out.println("Numar negativ");
        }
    }
}
