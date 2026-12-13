import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutosDAO {

    public boolean cadastrarProduto(ProdutosDTO produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
        Connection conn = new conectaDAO().connectDB();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            prep.executeUpdate();
            return true;
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ProdutosDAO: " + erro.getMessage());
            return false;
        } finally {
            new conectaDAO().closeDB(conn);
        }
    }

    // Lista TODOS os produtos (sem filtro)
    public ArrayList<ProdutosDTO> listarProdutos() {
        ArrayList<ProdutosDTO> listagem = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos";
        Connection conn = new conectaDAO().connectDB();

        if (conn == null) {
            return listagem;
        }

        try (PreparedStatement prep = conn.prepareStatement(sql);
             ResultSet resultset = prep.executeQuery()) {

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos: " + erro.getMessage());
        } finally {
            new conectaDAO().closeDB(conn);
        }
        return listagem;
    }

    // Marca o produto como Vendido
    public boolean venderProduto(int id) {
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ? AND status = 'A Venda'";
        Connection conn = new conectaDAO().connectDB();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setInt(1, id);
            int linhas = prep.executeUpdate();
            return linhas > 0;
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao vender produto: " + erro.getMessage());
            return false;
        } finally {
            new conectaDAO().closeDB(conn);
        }
    }

    // Lista somente os produtos com status Vendido
    public ArrayList<ProdutosDTO> listarProdutosVendidos() {
        ArrayList<ProdutosDTO> vendidos = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos WHERE status = 'Vendido'";
        Connection conn = new conectaDAO().connectDB();

        if (conn == null) {
            return vendidos;
        }

        try (PreparedStatement prep = conn.prepareStatement(sql);
             ResultSet resultset = prep.executeQuery()) {

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                vendidos.add(produto);
            }
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar vendas: " + erro.getMessage());
        } finally {
            new conectaDAO().closeDB(conn);
        }
        return vendidos;
    }
}
