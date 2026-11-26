package pm_prova2_m;

public class Van extends Veiculo implements Avaliavel, Inspecionavel {

    private int maxPassageiros;
    private int somaNotas;
    private int quantidadeAvaliacoes;

    public Van(String placa, String modelo, int anoFabricacao, double valorDiaria,
            double quilometragem, StatusVeiculo status, int maxPassageiros) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.maxPassageiros = maxPassageiros;
    }

    public int getMaxPassageiros() {
        return maxPassageiros;
    }

    public void setMaxPassageiros(int maxPassageiros) {
        this.maxPassageiros = maxPassageiros;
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
        System.out.println("Van " + getModelo() + " avaliada com nota " + nota);
    }

    @Override
    public void realizarInspecao() {
        System.out.println("Inspecionando a van " + getModelo() + " (" + getPlaca() + ")...");
        if (getQuilometragem() > 80000) {
            System.out.println("Quilometragem alta, van enviada para manutencao.");
            setStatus(StatusVeiculo.MANUTENCAO);
        } else {
            System.out.println("Van aprovada na inspecao.");
        }
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("[VAN] Placa: " + getPlaca() + " | Modelo: " + getModelo()
                + " | Ano: " + getAnoFabricacao() + " | Diaria: R$" + getValorDiaria()
                + " | Km: " + getQuilometragem() + " | Status: " + getStatus()
                + " | Max passageiros: " + maxPassageiros
                + " | Media: " + String.format("%.1f", getMediaNotas())
                + " (" + quantidadeAvaliacoes + " avaliacoes)");
    }

    @Override
    public boolean possuiSeguroEspecial() {
        
        return true;
    }
}