import java.util.Scanner;

public class Raty {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double cena;
        int raty;

        while (true) {
            System.out.print("Podaj cenę towaru (100 - 10000 zł): ");
            cena = sc.nextDouble();
            if (cena >= 100 && cena <= 10000) break;
            System.out.println("Nieprawidłowa cena!");
        }

        while (true) {
            System.out.print("Podaj liczbę rat (6 - 48): ");
            raty = sc.nextInt();
            if (raty >= 6 && raty <= 48) break;
            System.out.println("Nieprawidłowa liczba rat!");
        }

        double oprocentowanie;
        if (raty <= 12)
            oprocentowanie = 0.025;
        else if (raty <= 24)
            oprocentowanie = 0.05;
        else
            oprocentowanie = 0.10;

        double kwotaZRata = cena * (1 + oprocentowanie);
        double rataMiesieczna = kwotaZRata / raty;

        System.out.printf("Miesięczna rata: %.2f zł%n", rataMiesieczna);
    }
}