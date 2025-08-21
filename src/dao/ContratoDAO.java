package dao;

import model.Contrato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContratoDAO {
    public void cadastrarContrato(Contrato contrato) throws SQLException {
        String sql = "INSERT INTO contratos (id_imovel, id_cliente, valor, data_inicio, data_fim) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, contrato.getIdImovel());
            stmt.setInt(2, contrato.getIdCliente());
            stmt.setDouble(3, contrato.getValor());
            stmt.setString(4, contrato.getDataInicio().toString());
            stmt.setString(5, contrato.getDataFim().toString());
            stmt.executeUpdate();
        }
    }

    public List<Contrato> listarContratosAtivos() throws SQLException {
        List<Contrato> contratos = new ArrayList<>();
        String sql = "SELECT * FROM contratos WHERE data_fim >= date('now')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Contrato contrato = new Contrato(
                    rs.getInt("id"),
                    rs.getInt("id_imovel"),
                    rs.getInt("id_cliente"),
                    rs.getDouble("valor"),
                    LocalDate.parse(rs.getString("data_inicio")),
                    LocalDate.parse(rs.getString("data_fim"))
                );
                contratos.add(contrato);
            }
        }
        return contratos;
    }

    public List<Contrato> listarContratosExpirando() throws SQLException {
        List<Contrato> contratos = new ArrayList<>();
        String sql = "SELECT * FROM contratos WHERE data_fim BETWEEN date('now') AND date('now', '+30 days')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Contrato contrato = new Contrato(
                    rs.getInt("id"),
                    rs.getInt("id_imovel"),
                    rs.getInt("id_cliente"),
                    rs.getDouble("valor"),
                    LocalDate.parse(rs.getString("data_inicio")),
                    LocalDate.parse(rs.getString("data_fim"))
                );
                contratos.add(contrato);
            }
        }
        return contratos;
    }
}