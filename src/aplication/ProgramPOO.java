package aplication;
import entities.Triangle;
import java.util.Scanner;
import java.lang.Math;

public class ProgramPOO {
    public static void main(String[] args) {
        Triangle x, y;
        x = new Triangle();
        y = new Triangle();

        Scanner sc = new Scanner(System.in);

        System.out.println("Entre com os valores do triangulo X: ");
        x.a = sc.nextDouble();
        x.b = sc.nextDouble();
        x.c = sc.nextDouble();
        System.out.println("Entre com os valores do triangulo Y: ");
        y.a = sc.nextDouble();
        y.b = sc.nextDouble();
        y.c = sc.nextDouble();

        double areax = x.area();
        double areay = y.area();

        System.out.printf("Area triangulo X: %.2f \nArea triangulo Y: %.2f", areax, areay);
        if (areax > areay) {
            System.out.println("\nMaior area: X");
        }
        else {
            System.out.println("\nMaior area: Y");
        }

        sc.close();
    }
}
