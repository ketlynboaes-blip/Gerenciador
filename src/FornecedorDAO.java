import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
public class FornecedorDAO {
    public FornecedorDAO() {
        criarTabela();
    }
    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS fornecedors (id INTEGER PRIMARY KEY AUTOINCREMENT, razaoSocial TEXT NOT NULL, cnpj TEXT NOT NULL, telefone TEXT NOT NULL, cidade TEXT NOT NULL, prazoEntregaDias INTEGER NOT NULL, valorMedioCompra REAL NOT NULL, dataCadastro TEXT NOT NULL)";
        try (Connection conexao = Conexao.conectar();
             Statement comando = conexao.createStatement()) {
            comando.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Não foi possível preparar o banco de dados: " + e.getMessage(), e);
        }
    }
    public void cadastrar(Fornecedor item) throws SQLException {
        String sql = "INSERT INTO fornecedors (razaoSocial, cnpj, telefone, cidade, prazoEntregaDias, valorMedioCompra, dataCadastro) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, item.getRazaoSocial());
            comando.setString(2, item.getCnpj());
            comando.setString(3, item.getTelefone());
            comando.setString(4, item.getCidade());
            comando.setInt(5, item.getPrazoEntregaDias());
            comando.setDouble(6, item.getValorMedioCompra());
            comando.setString(7, item.getDataCadastro().toString());
            comando.executeUpdate();
        }
    }
    public List<Fornecedor> listar() throws SQLException {
        List<Fornecedor> registros = new ArrayList<>();
        String sql = "SELECT * FROM fornecedors ORDER BY id";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {
            while (resultado.next()) {
                registros.add(mapear(resultado));
            }
        }
        return registros;
    }
    public void atualizar(Fornecedor item) throws SQLException {
        String sql = "UPDATE fornecedors SET razaoSocial = ?, cnpj = ?, telefone = ?, cidade = ?, prazoEntregaDias = ?, valorMedioCompra = ?, dataCadastro = ? WHERE id = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, item.getRazaoSocial());
            comando.setString(2, item.getCnpj());
            comando.setString(3, item.getTelefone());
            comando.setString(4, item.getCidade());
            comando.setInt(5, item.getPrazoEntregaDias());
            comando.setDouble(6, item.getValorMedioCompra());
            comando.setString(7, item.getDataCadastro().toString());
            comando.setInt(8, item.getId());
            comando.executeUpdate();
        }
    }
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM fornecedors WHERE id = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, id);
            comando.executeUpdate();
        }
    }
    private Fornecedor mapear(ResultSet resultado) throws SQLException {
        return new Fornecedor(resultado.getInt("id"),
                resultado.getString("razaoSocial"),
                resultado.getString("cnpj"),
                resultado.getString("telefone"),
                resultado.getString("cidade"),
                resultado.getInt("prazoEntregaDias"),
                resultado.getDouble("valorMedioCompra"),
                Date.valueOf(resultado.getString("dataCadastro"))
        );
    }
}
