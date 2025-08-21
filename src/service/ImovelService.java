package service;

import dao.ImovelDAO;
import model.Imovel;

import java.sql.SQLException;

public class ImovelService {
    private ImovelDAO imovelDAO = new ImovelDAO();

    public void cadastrarImovel(String endereco, String tipo, double area, double valorAluguel, boolean disponivel) {
        try {
            Imovel imovel = new Imovel(0, endereco, tipo, area, valorAluguel, disponivel);
            imovelDAO.cadastrarImovel(imovel);
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar imóvel: " + e.getMessage());
        }
    }
}