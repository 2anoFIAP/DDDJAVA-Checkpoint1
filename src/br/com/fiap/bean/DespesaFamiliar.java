// RM: 561848 e 562719
// Nomes: Guilherme de Araujo Moreira e João Vitor Parizotto Rocha
package br.com.fiap.bean;

public class DespesaFamiliar {
    public double rendaFamiliar;
    public int numeroDeMoradores;
    public double gastoComLuz;
    public double gastoComAgua;
    public double gastoComInternet;
    public double valorMensalidadeDaAcademia;

    public double calcularTotalDeDespesas(){
        double totalAcademia = valorMensalidadeDaAcademia * numeroDeMoradores;
        return gastoComLuz + gastoComAgua + gastoComInternet + totalAcademia;
    }

    public double calcularRendaFamiliarLiquida(){
        return rendaFamiliar - calcularTotalDeDespesas();
    }
}
