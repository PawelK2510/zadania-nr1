import java.util.Scanner;

public class Kalkulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Prosty kalkulator: dodawanie, odejmowanie, mnożenie, dzielenie");

        System.out.print("Podaj pierwszą liczbę: ");
        double a = sc.nextDouble();

        System.out.print("Podaj symbol operacji (+, -, *, /): ");
        char op = sc.next().charAt(0);

        System.out.print("Podaj drugą liczbę: ");
        double b = sc.nextDouble();

        switch (op) {
            case '+':
                System.out.println("Wynik: " + (a + b));
                break;
            case '-':
                System.out.println("Wynik: " + (a - b));
                break;
            case '*':
                System.out.println("Wynik: " + (a * b));
                break;
            case '/':
                if (b == 0)
                    System.out.println("Błąd: dzielenie przez zero!");
                else
                    System.out.println("Wynik: " + (a / b));
                break;
            default:
                System.out.println("Nieprawidłowy symbol operacji!");
        }

        System.out.println("Naciśnij Enter, aby zakończyć...");
        sc.nextLine(); // czyszczenie bufora
        sc.nextLine();
    }
}