package pm_prova2_m;

public class Carro extends Veiculo implements Avaliavel {

    private int quantidadePortas;
    private int somaNotas;
    private int quantidadeAvaliacoes;

    public Carro(String placa, String modelo, int anoFabricacao, double valorDiaria,
            double quilometragem, StatusVeiculo status, int quantidadePortas) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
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
            System.out.println("Nota invalida! Use de 1 a 5 .");
            return;
        }
        somaNotas += nota;
        quantidadeAvaliacoes++;
        System.out.println("Carro " + getModelo() + " avaliado com nota " + nota);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("[CARRO] Placa: " + getPlaca() + " | Modelo: " + getModelo()
                + " | Ano: " + getAnoFabricacao() + " | Diaria: R$" + getValorDiaria()
                + " | Km: " + getQuilometragem() + " | Status: " + getStatus()
                + " | Portas: " + quantidadePortas
                + " | Media: " + String.format("%.1f", getMediaNotas())
                + " (" + quantidadeAvaliacoes + " avaliacoes)");
    }

    @Override
    public boolean possuiSeguroEspecial() {
        return false;
    }
}