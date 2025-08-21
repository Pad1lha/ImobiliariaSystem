package service;

import dao.ClienteDAO;
import dao.ContratoDAO;
import dao.ImovelDAO;
import model.Cliente;
import model.Contrato;
import model.Imovel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RelatorioService {
    private ImovelDAO imovelDAO = new ImovelDAO();
    private ContratoDAO contratoDAO = new ContratoDAO();
    private ClienteDAO clienteDAO = new ClienteDAO();

    public void listarImoveisDisponiveis() {
        try {
            List<Imovel> imoveis = imovelDAO.listarImoveisDisponiveis();
            System.out.println("\n=== Imóveis Disponíveis ===");
            for (Imovel imovel : imoveis) {
                System.out.printf("ID: %d, Endereço: %s, Tipo: %s, Área: %.2fm², Valor: R$%.2f%n",
                    imovel.getId(), imovel.getEndereco(), imovel.getTipo(), imovel.getArea(), imovel.getValorAluguel());
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar imóveis: " + e.getMessage());
        }
    }

    public void listarContratosAtivos() {
        try {
            List<Contrato> contratos = contratoDAO.listarContratosAtivos();
            System.out.println("\n=== Contratos Ativos ===");
            for (Contrato contrato : contratos) {
                System.out.printf("ID: %d, Imóvel ID: %d, Cliente ID: %d, Valor: R$%.2f, Início: %s, Fim: %s%n",
                    contrato.getId(), contrato.getIdImovel(), contrato.getIdCliente(), contrato.getValor(),
                    contrato.getDataInicio(), contrato.getDataFim());
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar contratos: " + e.getMessage());
        }
    }

    public void listarClientesComMaisContratos() {
        try {
            String sql = "SELECT c.id, c.nome, COUNT(con.id) as total_contratos " +
                        "FROM clientes c LEFT JOIN contratos con ON c.id = con.id_cliente " +
                        "GROUP BY c.id, c.nome ORDER BY total_contratos DESC";
            try (Connection conn = dao.DatabaseConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                System.out.println("\n=== Clientes com Mais Contratos ===");
                while (rs.next()) {
                    System.out.printf("ID: %d, Nome: %s, Total Contratos: %d%n",
                        rs.getInt("id"), rs.getString("nome"), rs.getInt("total_contratos"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
        }
    }

    public void listarContratosExpirando() {
        try {
            List<Contrato> contratos = contratoDAO.listarContratosExpirando();
            System.out.println("\n=== Contratos Expirando em 30 Dias ===");
            for (Contrato contrato : contratos) {
                System.out.printf("ID: %d, Imóvel ID: %d, Cliente ID: %d, Valor: R$%.2f, Início: %s, Fim: %s%n",
                    contrato.getId(), contrato.getIdImovel(), contrato.getIdCliente(), contrato.getValor(),
                    contrato.getDataInicio(), contrato.getDataFim());
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar contratos expirando: " + e.getMessage());
        }
    }
}