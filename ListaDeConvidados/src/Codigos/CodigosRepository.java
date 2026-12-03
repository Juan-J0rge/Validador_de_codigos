package Codigos;

import Conexao.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CodigosRepository {

    Connection connection = Conexao.getIntancia().connection();

        public void salvarCodigos(String codigo) {
            String sql = "INSERT INTO codigos (codigo) VALUES (?)";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {

                stmt.setString(1, codigo);
                stmt.executeUpdate();

            } catch (SQLException ex) {
                System.out.println("Erro ao Inserir o codigo");
                ex.printStackTrace();
            }
        }

        public boolean existeDisponivel(String codigo) {
            String sql = "SELECT * FROM codigos WHERE codigo = ? AND validado = false ";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setString(1, codigo);
                ResultSet rs = stmt.executeQuery();

                return rs.next();

            }catch (SQLException ex) {
                System.out.println("Erro ao buscar codigo");
                ex.printStackTrace();
                return false;
            }
        }

        public int contarCodigos() {
            String sql = "SELECT COUNT(*) FROM codigos";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            rs.next();
            return rs.getInt(1);

            } catch (SQLException ex) {
                System.out.println("Erro ao executar");
                 ex.printStackTrace();
                return 0;
            }

        }

        public boolean marcarComoValidado(String codigo, int usuarioId) {
            String sql = "UPDATE codigos SET usuario_id = ?, validado = true WHERE codigo = ? AND validado = false";

            try(PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, usuarioId);
                stmt.setString(2, codigo);

                int linhasAfetadas = stmt.executeUpdate();
                return linhasAfetadas > 0;

            }catch (SQLException ex) {
                System.out.println("Erro ao validar codigo");
                ex.printStackTrace();
                return false;
            }
        }

        public List<String> listarLivres() {
            String sql = "SELECT codigo FROM codigos WHERE validado = false ORDER BY id";

            List<String> livres = new ArrayList<>();

            try(PreparedStatement stmt = connection.prepareStatement(sql)) {
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {

                    livres.add(rs.getString("codigo"));

                }
            } catch (SQLException ex) {
                System.out.println("Erro ao listar codigos livres");
                ex.printStackTrace();
            }
            return livres;
        }




    }

