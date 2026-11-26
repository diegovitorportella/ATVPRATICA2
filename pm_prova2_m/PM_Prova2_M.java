package pm_prova2_m;

import java.util.ArrayList;
import java.util.Scanner;

public class PM_Prova2_M {

    static ArrayList<Veiculo> veiculos = new ArrayList<>();
    static ArrayList<Aluguel> alugueis = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        criarDadosIniciais();

        int opcao;
        do {
            exibirMenu();
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1:
                    associarVeiculo();
                    break;
                case 2:
                    exibirVeiculos();
                    break;
                case 3:
                    exibirAlugueis();
                    break;
                case 4:
                    exibirDisponiveis();
                    break;
                case 5:
                    avaliar();
                    break;
                case 6:
                    inspecionar();
                    break;
                case 7:
                    removerEmManutencao();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
    }

    public static void criarDadosIniciais() {
        veiculos.add(new Carro("ABCD123", "Onix", 2022, 150.0, 15000, StatusVeiculo.DISPONIVEL, 4));
        veiculos.add(new Moto("EFGH456", "Hornet", 2020, 80.0, 35000, StatusVeiculo.DISPONIVEL, 160));
        veiculos.add(new Van("IJKL789", "Sprinter", 2021, 300.0, 50000, StatusVeiculo.DISPONIVEL, 15));

        alugueis.add(new Basico("Diego Portella", 3, 0, StatusAluguel.ATIVO));
        alugueis.add(new Executivo("Glender Bras", 5, 0, StatusAluguel.ATIVO, "Laerte"));
    }

    public static void exibirMenu() {
        System.out.println("\n===== LOCADORA DE VEICULOS =====");
        System.out.println("1 - Associar veiculo a um aluguel");
        System.out.println("2 - Exibir todos os veiculos");
        System.out.println("3 - Exibir todos os alugueis");
        System.out.println("4 - Exibir veiculos disponiveis");
        System.out.println("5 - Avaliar");
        System.out.println("6 - Realizar inspecao");
        System.out.println("7 - Remover veiculos em manutencao");
        System.out.println("0 - Sair");
    }

    public static int lerInt(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido!");
            }
        }
    }
       
    public static void associarVeiculo() {
        if (alugueis.isEmpty()) {
            System.out.println("Nao ha alugueis cadastrados.");
            return;
        }
        ArrayList<Veiculo> disponiveis = listaDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("Nao ha veiculos disponiveis.");
            return;
        }

        for (int i = 0; i < alugueis.size(); i++) {
            System.out.println("Aluguel " + (i + 1));
            alugueis.get(i).exibirDetalhes();
        }
        int a = lerInt("Numero do aluguel: ");
        if (a < 1 || a > alugueis.size()) {
            System.out.println("Aluguel invalido!");
            return;
        }

        System.out.println("Veiculos disponiveis:");
        for (int i = 0; i < disponiveis.size(); i++) {
            System.out.print((i + 1) + " - ");
            disponiveis.get(i).exibirDetalhes();
        }
        int v = lerInt("Numero do veiculo: ");
        if (v < 1 || v > disponiveis.size()) {
            System.out.println("Veiculo invalido!");
            return;
        }

        Aluguel aluguel = alugueis.get(a - 1);
        Veiculo veiculo = disponiveis.get(v - 1);
        aluguel.adicionarVeiculo(veiculo);
        veiculo.setStatus(StatusVeiculo.ALUGADO);
        System.out.println("Veiculo " + veiculo.getPlaca() + " associado ao aluguel de "
                + aluguel.getNomeCliente() + "!");
    }
    
    public static void exibirVeiculos() {
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veiculo cadastrado.");
            return;
        }
        for (Veiculo v : veiculos) {
            v.exibirDetalhes();
        }
    }
    
    public static void exibirAlugueis() {
        if (alugueis.isEmpty()) {
            System.out.println("Nenhum aluguel cadastrado.");
            return;
        }
        for (Aluguel a : alugueis) {
            a.exibirDetalhes();
        }
    }

    public static ArrayList<Veiculo> listaDisponiveis() {
        ArrayList<Veiculo> lista = new ArrayList<>();
        for (Veiculo v : veiculos) {
            if (v.getStatus() == StatusVeiculo.DISPONIVEL) {
                lista.add(v);
            }
        }
        return lista;
    }


    public static void exibirDisponiveis() {
        ArrayList<Veiculo> lista = listaDisponiveis();
        if (lista.isEmpty()) {
            System.out.println("Nenhum veiculo disponivel.");
            return;
        }
        for (Veiculo v : lista) {
            v.exibirDetalhes();
        }
    }
 
    public static void avaliar() {
        ArrayList<Avaliavel> avaliaveis = new ArrayList<>();
        for (Veiculo v : veiculos) {
            if (v instanceof Avaliavel) {
                avaliaveis.add((Avaliavel) v);
            }
        }
        for (Aluguel a : alugueis) {
            if (a instanceof Avaliavel) {
                avaliaveis.add((Avaliavel) a);
            }
        }

        if (avaliaveis.isEmpty()) {
            System.out.println("Nada para avaliar.");
            return;
        }

        for (int i = 0; i < avaliaveis.size(); i++) {
            System.out.print((i + 1) + " - ");
            Avaliavel av = avaliaveis.get(i);
            if (av instanceof Veiculo) {
                ((Veiculo) av).exibirDetalhes();
            } else if (av instanceof Aluguel) {
                ((Aluguel) av).exibirDetalhes();
            }
        }
        int op = lerInt("Qual deseja avaliar: ");
        if (op < 1 || op > avaliaveis.size()) {
            System.out.println("Opcao invalida!");
            return;
        }
        int nota = lerInt("Nota (1 a 5): ");
        avaliaveis.get(op - 1).avaliar(nota);
    }

   
    public static void inspecionar() {
        ArrayList<Inspecionavel> inspecionaveis = new ArrayList<>();
        for (Veiculo v : veiculos) {
            if (v instanceof Inspecionavel) {
                inspecionaveis.add((Inspecionavel) v);
            }
        }

        if (inspecionaveis.isEmpty()) {
            System.out.println("Nenhum veiculo pode ser inspecionado.");
            return;
        }

        for (int i = 0; i < inspecionaveis.size(); i++) {
            System.out.print((i + 1) + " - ");
            ((Veiculo) inspecionaveis.get(i)).exibirDetalhes();
        }
        int op = lerInt("Qual deseja inspecionar: ");
        if (op < 1 || op > inspecionaveis.size()) {
            System.out.println("Opcao invalida!");
            return;
        }
        inspecionaveis.get(op - 1).realizarInspecao();
    }


    public static void removerEmManutencao() {
        ArrayList<Veiculo> remover = new ArrayList<>();
        for (Veiculo v : veiculos) {
            if (v.getStatus() == StatusVeiculo.MANUTENCAO) {
                remover.add(v);
            }
        }

        if (remover.isEmpty()) {
            System.out.println("Nenhum veiculo em manutencao.");
            return;
        }

        for (Veiculo v : remover) {
            veiculos.remove(v);
            for (Aluguel a : alugueis) {
                a.removerVeiculo(v);
            }
            System.out.println("Veiculo " + v.getPlaca() + " removido.");
        }
    }
}