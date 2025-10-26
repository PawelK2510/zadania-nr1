import java.util.Scanner;

public class temp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj temperaturę w stopniach Celsjusza: ");
        double celsius = sc.nextDouble();
        double fahrenheit = 1.8 * celsius + 32.0;
        System.out.printf("Temperatura w stopniach Fahrenheita: %.2f%n", fahrenheit);
    }
}