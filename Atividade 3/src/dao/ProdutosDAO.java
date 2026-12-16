package dao;

import model.ProdutosDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutosDAO {

    public boolean cadastrarProduto(ProdutosDTO produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            prep.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar produto:");
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() throws SQLException {
        ArrayList<ProdutosDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM produtos";

        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql);
             ResultSet rs = prep.executeQuery()) {

            while (rs.next()) {
                ProdutosDTO p = new ProdutosDTO();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setValor(rs.getInt("valor"));
                p.setStatus(rs.getString("status"));
                lista.add(p);
            }
        }
        return lista;
    }

    public ArrayList<ProdutosDTO> listarProdutosVendidos() throws SQLException {
        ArrayList<ProdutosDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";

        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql);
             ResultSet rs = prep.executeQuery()) {

            while (rs.next()) {
                ProdutosDTO p = new ProdutosDTO();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setValor(rs.getInt("valor"));
                p.setStatus(rs.getString("status"));
                lista.add(p);
            }
        }
        return lista;
    }

    public boolean venderProduto(int id) {
        String sql = "UPDATE produtos SET status = ? WHERE id = ?";

        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, "Vendido");
            prep.setInt(2, id);
            return prep.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao vender produto:");
            e.printStackTrace();
            return false;
        }
    }

    public boolean editarProduto(ProdutosDTO produto) {
        String sql = "UPDATE produtos SET nome = ?, valor = ? WHERE id = ?";

        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setInt(3, produto.getId());
            return prep.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao editar produto:");
            e.printStackTrace();
            return false;
        }
    }

    public void excluirProduto(int idProduto) throws SQLException {
        String sql = "DELETE FROM produtos WHERE id = ?";

        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setInt(1, idProduto);
            prep.executeUpdate();
        }
    }

    public void atualizarProduto(ProdutosDTO dto) throws SQLException {
        String sql = "UPDATE produtos SET nome = ?, valor = ?, status = ? WHERE id = ?";

        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, dto.getNome());
            prep.setInt(2, dto.getValor());
            prep.setString(3, dto.getStatus());
            prep.setInt(4, dto.getId());
            prep.executeUpdate();
        }
    }
}