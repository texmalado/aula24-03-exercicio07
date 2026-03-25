import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        // Nome: Rafael Caetano Braga
        // Matrícula: 1261937255

        Scanner scanner = new Scanner(System.in);

        double nota;

        System.out.println("Digite a nota (0 a 100): ");
        nota = scanner.nextDouble();

        while (nota < 0 || nota > 100) {
            System.out.println("Nota inválida. Tente novamente!");
            System.out.println("Digite a nota (0 a 100): ");
            nota = scanner.nextDouble();
        }
        if (nota >= 90)
            System.out.println("Conceito: A");
        else if (nota >= 75 & nota < 90)
            System.out.println("Conceito: B");
        else if (nota >= 60 & nota < 75)
            System.out.println("Conceito: C");
        else
            System.out.println("Conceito: D (Reprovado)");
    }
}
