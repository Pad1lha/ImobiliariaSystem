import service.ImovelService;
import service.ClienteService;
import service.ContratoService;
import service.RelatorioService;

import java.util.Scanner;

public class Main {
    private static ImovelService imovelService = new ImovelService();
    private static ClienteService clienteService = new ClienteService();
    private static ContratoService contratoService = new ContratoService();
    private static RelatorioService relatorioService = new RelatorioService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Sistema de Gestão Imobiliária ===");
            System.out.println("1. Cadastrar Imóvel");
            System.out.println("2. Cadastrar Cliente");
            System.out.println("3. Cadastrar Contrato");
            System.out.println("4. Listar Imóveis Disponíveis");
            System.out.println("5. Listar Contratos Ativos");
            System.out.println("6. Listar Clientes com Mais Contratos");
            System.out.println("7. Listar Contratos Expirando em 30 Dias");
            System.out.println("8. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    cadastrarImovel();
                    break;
                case 2:
                    cadastrarCliente();
                    break;
                case 3:
                    cadastrarContrato();
                    break;
                case 4:
                    relatorioService.listarImoveisDisponiveis();
                    break;
                case 5:
                    relatorioService.listarContratosAtivos();
                    break;
                case 6:
                    relatorioService.listarClientesComMaisContratos();
                    break;
                case 7:
                    relatorioService.listarContratosExpirando();
                    break;
                case 8:
                    System.out.println("Saindo...");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarImovel() {
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        System.out.print("Tipo (Casa/Apartamento): ");
        String tipo = scanner.nextLine();
        System.out.print("Área (m²): ");
        double area = scanner.nextDouble();
        System.out.print("Valor Aluguel: ");
        double valorAluguel = scanner.nextDouble();
        scanner.nextLine(); // Limpar buffer
        System.out.print("Disponível (S/N): ");
        boolean disponivel = scanner.nextLine().equalsIgnoreCase("S");

        imovelService.cadastrarImovel(endereco, tipo, area, valorAluguel, disponivel);
        System.out.println("Imóvel cadastrado com sucesso!");
    }

    private static void cadastrarCliente() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        clienteService.cadastrarCliente(nome, cpf, telefone);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    private static void cadastrarContrato() {
        System.out.print("ID do Imóvel: ");
        int idImovel = scanner.nextInt();
        System.out.print("ID do Cliente: ");
        int idCliente = scanner.nextInt();
        System.out.print("Valor do Contrato: ");
        double valor = scanner.nextDouble();
        System.out.print("Data de Início (YYYY-MM-DD): ");
        String dataInicio = scanner.next();
        System.out.print("Data de Fim (YYYY-MM-DD): ");
        String dataFim = scanner.next();

        contratoService.cadastrarContrato(idImovel, idCliente, valor, dataInicio, dataFim);
        System.out.println("Contrato cadastrado com sucesso!");
    }
}