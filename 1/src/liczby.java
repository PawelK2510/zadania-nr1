import java.util.Scanner;

public class liczby {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj trzy liczby całkowite: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = Math.max(a, Math.max(b, c));
        int min = Math.min(a, Math.min(b, c));

        System.out.println("Największa liczba: " + max);
        System.out.println("Najmniejsza liczba: " + min);
    }
}