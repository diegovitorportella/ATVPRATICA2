package pm_prova2_m;

public class Executivo extends Aluguel implements Avaliavel {

    private String nomeMotorista;
    private int somaNotas;
    private int quantidadeAvaliacoes;

    public Executivo(String nomeCliente, int quantidadeDias, double valorTotal,
            StatusAluguel status, String nomeMotorista) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
        this.nomeMotorista = nomeMotorista;
    }

    public String getNomeMotorista() {
        return nomeMotorista;
    }

    public void setNomeMotorista(String nomeMotorista) {
        this.nomeMotorista = nomeMotorista;
    }

    public double getMediaNotas() {
        if (quantidadeAvaliacoes == 0) {
            return 0;
        }
        return (double) somaNotas / quantidadeAvaliacoes;
    }

    @Override
    public void avaliar(int nota) {
        if (nota < 1 || nota > 5) {
            System.out.println("Nota invalida! Use de 1 a 5.");
            return;
        }
        somaNotas += nota;
        quantidadeAvaliacoes++;
        System.out.println("Aluguel do cliente " + getNomeCliente() + " avaliado com nota " + nota);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("[EXECUTIVO] Cliente: " + getNomeCliente() + " | Dias: " + getQuantidadeDias()
                + " | Total: R$" + getValorTotal() + " | Status: " + getStatus()
                + " | Km ilimitada | Motorista: " + nomeMotorista
                + " | Seguro: " + (possuiSeguroIncluso() ? "sim" : "nao")
                + " | Media: " + String.format("%.1f", getMediaNotas())
                + " (" + quantidadeAvaliacoes + " avaliacoes)");
        exibirVeiculos();
    }

    @Override
    public boolean possuiSeguroIncluso() {
        return false;
    }
}