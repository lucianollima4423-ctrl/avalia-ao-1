import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] bimestrais = new double[4];
        double[] semestrais = new double[4];

        double somaTotal = 0;

        System.out.println("=== SISTEMA ESCOLAR ===");
        System.out.println("Cadastro de Notas");
        System.out.println("----------------------");

        // Coletando notas bimestrais
        System.out.println("\nDigite as 4 notas BIMESTRAIS:");
        for (int i = 0; i < 4; i++) {
            System.out.print("Nota bimestral " + (i + 1) + ": ");
            bimestrais[i] = sc.nextDouble();
            somaTotal += bimestrais[i];
        }

        // Coletando notas semestrais
        System.out.println("\nDigite as 4 notas SEMESTRAIS:");
        for (int i = 0; i < 4; i++) {
            System.out.print("Nota semestral " + (i + 1) + ": ");
            semestrais[i] = sc.nextDouble();
            somaTotal += semestrais[i];
        }

        // Média final das 8 notas
        double mediaFinal = somaTotal / 8;

        System.out.println("\n===== RESULTADO FINAL =====");
        System.out.println("Soma das 8 notas: " + somaTotal);
        System.out.println("Média final: " + mediaFinal);

        if (mediaFinal >= 7) {
            System.out.println("Situação: APROVADO!");
        } else if (mediaFinal >= 5) {
            System.out.println("Situação: RECUPERAÇÃO");
        } else {
            System.out.println("Situação: REPROVADO");
        }

        sc.close();
    }
}
