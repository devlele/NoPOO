package aplication;
import java.util.Scanner;
import java.lang.Math;

public class Program {
    public static void main(String[] args){
        double xa, xb, xc, ya, yb, yc, p, areax, areay;

        Scanner sc = new Scanner(System.in);
        System.out.println("Entre com as medidas do triangulo X: ");
        xa = sc.nextDouble();
        xb = sc.nextDouble();
        xc = sc.nextDouble();
        p = (xa + xb + xc)/2;
        areax = Math.sqrt(p*(p-xa)*(p-xb)*(p-xc));
        System.out.println("Entre com as medidas do triangulo y: ");
        ya = sc.nextDouble();
        yb = sc.nextDouble();
        yc = sc.nextDouble();
        p = (ya + yb + yc)/2;
        areay = Math.sqrt(p*(p-ya)*(p-yb)*(p-yc));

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
