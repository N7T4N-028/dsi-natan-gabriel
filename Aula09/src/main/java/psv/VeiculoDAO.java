package psv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VeiculoDAO {

    private final Connection conexao;

    public VeiculoDAO(Connection conexao) {
        this.conexao = conexao;
    }

    public void cadastrar(VeiculoBean veiculo) throws SQLException {
        String sql = "INSERT INTO veiculo (placa, modelo, fabricante, ano) VALUES (?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, veiculo.getPlaca());
            comando.setString(2, veiculo.getModelo());
            comando.setString(3, veiculo.getFabricante());
            comando.setInt(4, veiculo.getAno());
            comando.executeUpdate();
        }
    }

    public void atualizar(VeiculoBean veiculo) throws SQLException {
        String sql = "UPDATE veiculo SET modelo = ?, fabricante = ?, ano = ? WHERE placa = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, veiculo.getModelo());
            comando.setString(2, veiculo.getFabricante());
            comando.setInt(3, veiculo.getAno());
            comando.setString(4, veiculo.getPlaca());
            comando.executeUpdate();
        }
    }

    public void remover(String placa) throws SQLException {
        String sql = "DELETE FROM veiculo WHERE placa = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, placa);
            comando.executeUpdate();
        }
    }

    public List<VeiculoBean> consultarTodos() throws SQLException {
        List<VeiculoBean> lista = new ArrayList<>();
        String sql = "SELECT placa, modelo, fabricante, ano FROM veiculo ORDER BY placa";

        try (PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                VeiculoBean veiculo = new VeiculoBean();
                veiculo.setPlaca(resultado.getString("placa"));
                veiculo.setModelo(resultado.getString("modelo"));
                veiculo.setFabricante(resultado.getString("fabricante"));
                veiculo.setAno(resultado.getInt("ano"));
                lista.add(veiculo);
            }
        }
        return lista;
    }
}
