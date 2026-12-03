package Usuarios;

import Conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    Connection connection = Conexao.getIntancia().connection();
    public int salvar(String nome, int idade) {
        String sql = "INSERT INTO usuarios (nome, idade) VALUES (?,?) RETURNING id";

        try(PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setInt(2, idade);
            ResultSet rs = stmt.executeQuery();
            rs.next();
            return rs.getInt(1);

        } catch (SQLException ex) {
            System.out.println("Erro ao inserir usuario");
            ex.printStackTrace();
            return -1;
        }
    }

    public List<String> listarConfirmados() {
        String sql = "SELECT u.nome, u.idade, c.codigo FROM usuarios u "
                + "JOIN codigos c ON c.usuario_id = u.id ORDER BY u.nome";

        List<String> confirmados = new ArrayList<>();

        try(PreparedStatement stmt = connection.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                String linha = rs.getString("nome") + " (" + rs.getInt("idade")
                        + " anos) - convite " + rs.getString("codigo");
                confirmados.add(linha);

            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar confirmados");
            ex.printStackTrace();
        }
        return confirmados;
    }
}
