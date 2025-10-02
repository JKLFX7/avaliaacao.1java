import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] notas = new double[8];

        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = input.nextDouble();
        }

        // Cálculo das médias bimestrais
        double bimestre1 = notas[0];
        double bimestre2 = notas[1];
        double bimestre3 = notas[2];
        double bimestre4 = notas[3];
        double bimestre5 = notas[4];
        double bimestre6 = notas[5];
        double bimestre7 = notas[6];
        double bimestre8 = notas[7];

        // Cálculo das médias semestrais
        double semestre1 = (bimestre1 + bimestre2 + bimestre3 + bimestre4) / 4;
        double semestre2 = (bimestre5 + bimestre6 + bimestre7 + bimestre8) / 4;

        // Cálculo da média final
        double mediaFinal = (semestre1 + semestre2) / 2;

        // Exibição dos resultados
        System.out.println("\n--- Práticas ---");
        System.out.println("1º Bimestre: " + bimestre1);
        System.out.println("2º Bimestre: " + bimestre2);
        System.out.println("3º Bimestre: " + bimestre3);
        System.out.println("4º Bimestre: " + bimestre4);
        System.out.println("1º Semestre: " + semestre1);
        System.out.println("---------------------------");
        System.out.println("5º Bimestre: " + bimestre5);
        System.out.println("6º Bimestre: " + bimestre6);
        System.out.println("7º Bimestre: " + bimestre7);
        System.out.println("8º Bimestre: " + bimestre8);
        System.out.println("2º Semestre: " + semestre2);
        System.out.println("---------------------------");
        System.out.println("Média Final: " + mediaFinal);

        input.close();
    }
}
