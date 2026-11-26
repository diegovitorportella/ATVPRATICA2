package pm_prova2_m;

public class Basico extends Aluguel {

    private static final int LIMITE_KM_DIA = 100;

    public Basico(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
    }

    public int getLimiteKmTotal() {
        return LIMITE_KM_DIA * getQuantidadeDias();
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("[BASICO] Cliente: " + getNomeCliente() + " | Dias: " + getQuantidadeDias()
                + " | Total: R$" + getValorTotal() + " | Status: " + getStatus()
                + " | Limite: " + LIMITE_KM_DIA + " km/dia (" + getLimiteKmTotal() + " km no total)"
                + " | seguro: " + (possuiSeguroIncluso() ? "sim" : "nao"));
        exibirVeiculos();
    }

    @Override
    public boolean possuiSeguroIncluso() {
        return false;
    }
}