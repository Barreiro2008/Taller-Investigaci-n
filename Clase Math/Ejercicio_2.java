import java.util.Scanner;

public class Ejercicio_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese número: ");
        double num = sc.nextDouble();
        System.out.println("Valor absoluto: " + Math.abs(num));
        System.out.println("Redondeado: " + Math.round(num));
    }
}