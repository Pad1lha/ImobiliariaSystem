package service;

import dao.ClienteDAO;
import model.Cliente;

import java.sql.SQLException;

public class ClienteService {
    private ClienteDAO clienteDAO = new ClienteDAO();

    public void cadastrarCliente(String nome, String cpf, String telefone) {
        try {
            Cliente cliente = new Cliente(0, nome, cpf, telefone);
            clienteDAO.cadastrarCliente(cliente);
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
        }
    }
}