package dao;

import model.Imovel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ImovelDAO {
    public void cadastrarImovel(Imovel imovel) throws SQLException {
        String sql = "INSERT INTO imoveis (endereco, tipo, area, valor_aluguel, disponivel) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, imovel.getEndereco());
            stmt.setString(2, imovel.getTipo());
            stmt.setDouble(3, imovel.getArea());
            stmt.setDouble(4, imovel.getValorAluguel());
            stmt.setBoolean(5, imovel.isDisponivel());
            stmt.executeUpdate();
        }
    }

    public List<Imovel> listarImoveisDisponiveis() throws SQLException {
        List<Imovel> imoveis = new ArrayList<>();
        String sql = "SELECT * FROM imoveis WHERE disponivel = true";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Imovel imovel = new Imovel(
                    rs.getInt("id"),
                    rs.getString("endereco"),
                    rs.getString("tipo"),
                    rs.getDouble("area"),
                    rs.getDouble("valor_aluguel"),
                    rs.getBoolean("disponivel")
                );
                imoveis.add(imovel);
            }
        }
        return imoveis;
    }
}