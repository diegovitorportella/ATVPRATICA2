package pm_prova2_m;

public class Premium extends Aluguel {

    public Premium(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("[PREMIUM] Cliente: " + getNomeCliente() + " | Dias: " + getQuantidadeDias()
                + " | Total: R$" + getValorTotal() + " | Status: " + getStatus()
                + " | Km ilimitada | Seguro: " + (possuiSeguroIncluso() ? "sim" : "nao"));
        exibirVeiculos();
    }

    @Override
    public boolean possuiSeguroIncluso() {
        return true;
    }
}
