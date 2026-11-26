package pm_prova2_m;

public class Moto extends Veiculo implements Inspecionavel {

    private int cilindrada;

    public Moto(String placa, String modelo, int anoFabricacao, double valorDiaria,
            double quilometragem, StatusVeiculo status, int cilindrada) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public void realizarInspecao() {
        System.out.println("Inspecionando a moto " + getModelo() + " (" + getPlaca() + ")...");
        if (getQuilometragem() > 30000) {
            System.out.println("Quilometragem alta, moto enviada para manutencao.");
            setStatus(StatusVeiculo.MANUTENCAO);
        } else {
            System.out.println("Moto aprovada na inspecao.");
        }
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("[MOTO] Placa: " + getPlaca() + " | Modelo: " + getModelo()
                + " | Ano: " + getAnoFabricacao() + " | Diaria: R$" + getValorDiaria()
                + " | Km: " + getQuilometragem() + " | Status: " + getStatus()
                + " | Cilindrada: " + cilindrada + "cc");
    }

    @Override
    public boolean possuiSeguroEspecial() {
        return false;
    }
}