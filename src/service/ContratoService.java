package service;

import dao.ContratoDAO;
import model.Contrato;

import java.sql.SQLException;
import java.time.LocalDate;

public class ContratoService {
    private ContratoDAO contratoDAO = new ContratoDAO();

    public void cadastrarContrato(int idImovel, int idCliente, double valor, String dataInicio, String dataFim) {
        try {
            Contrato contrato = new Contrato(0, idImovel, idCliente, valor, LocalDate.parse(dataInicio), LocalDate.parse(dataFim));
            contratoDAO.cadastrarContrato(contrato);
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar contrato: " + e.getMessage());
        }
    }
}