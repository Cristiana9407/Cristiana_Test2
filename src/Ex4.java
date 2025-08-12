import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {

        Scanner numar = new Scanner(System.in);
        System.out.println("Introduceti numarul 1: ");
        System.out.println("Introduceti numarul 2: ");
        System.out.println("Introduceti numarul 3: ");

        int num1 = numar.nextInt();
        int num2 = numar.nextInt();
        int num3 = numar.nextInt();

        if (num1 == num2 && num2 == num3) {
            System.out.println("Toate numerele sunt egale");

        } else if (num1 != num2 && num1 != num3 && num2 != num3) {
            System.out.println("Toate numerele sunt diferite");

        } else {
            System.out.println("Nici nu sunt egale, nici diferite");
        }
        }
    }
