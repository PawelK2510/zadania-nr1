import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Podaj wagę (kg): ");
        double waga = sc.nextDouble();

        System.out.print("Podaj wzrost (cm): ");
        double wzrostCm = sc.nextDouble();

        double wzrostM = wzrostCm / 100.0;
        double bmi = waga / (wzrostM * wzrostM);

        System.out.printf("Twoje BMI: %.2f%n", bmi);

        if (bmi < 18.5)
            System.out.println("Niedowaga");
        else if (bmi <= 24.9)
            System.out.println("Waga prawidłowa");
        else
            System.out.println("Nadwaga");
    }
}