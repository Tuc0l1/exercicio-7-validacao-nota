//José Arthur Vicente Oliveira
//RA 126 194 8583
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
        int nota;
        System.out.print("Digite a nota (0 a 100): ");
        nota = entrada.nextInt();
        while (nota < 0 || nota > 100) {
            System.out.println("Nota invalida");
            System.out.print("Digite a nota: ");
            nota = entrada.nextInt();
        }
        if (nota >= 90) {
            System.out.println("Nota A");
        } else if (nota >= 75) {
            System.out.println("Nota B");
        } else if (nota >= 60) {
            System.out.println("Nota C");
        } else {
            System.out.println("D (Reprovado)");
        }
    }
}
