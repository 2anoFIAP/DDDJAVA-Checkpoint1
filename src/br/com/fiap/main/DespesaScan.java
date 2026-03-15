package br.com.fiap.main;

import br.com.fiap.bean.DespesaFamiliar;

import java.util.Scanner;

public class DespesaScan {
    public static void main(String[] args) {
        Scanner scan;
        DespesaFamiliar expenses = new DespesaFamiliar();
        double rendaFamiliar, gastoComLuz, gastoComAgua, gastoComInternet, valorMensalidadeDaAcademia;
        int numeroDeMoradores;
        try {
            scan = new Scanner(System.in);
            System.out.println("Digite a renda familiar: ");
            rendaFamiliar = scan.nextDouble();

            System.out.println("Digite o número de moradores: ");
            numeroDeMoradores = scan.nextInt();

            System.out.println("Digite o gasto com luz: ");
            gastoComLuz = scan.nextDouble();

            System.out.println("Digite o gasto com água: ");
            gastoComAgua = scan.nextDouble();

            System.out.println("Digite o gasto com internet: ");
            gastoComInternet = scan.nextDouble();

            System.out.println("Digite o valor da mensalidade da academia: ");
            valorMensalidadeDaAcademia = scan.nextDouble();

            expenses.rendaFamiliar = rendaFamiliar;
            expenses.numeroDeMoradores = numeroDeMoradores;
            expenses.gastoComLuz = gastoComLuz;
            expenses.gastoComAgua = gastoComAgua;
            expenses.gastoComInternet = gastoComInternet;
            expenses.valorMensalidadeDaAcademia = valorMensalidadeDaAcademia;

            System.out.printf("Renda Familiar: %.3f\n", expenses.rendaFamiliar);
            System.out.printf("Total de despesas da familia: %.3f\n", expenses.calcularTotalDeDespesas());
            System.out.printf("Renda liquida da familia:  %.3f\n", expenses.calcularRendaFamiliarLiquida());

        } catch (Exception e) {
            System.out.println("Formato invalido!");
        }
    }
}
