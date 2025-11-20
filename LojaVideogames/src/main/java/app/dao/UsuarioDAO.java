package app.dao; // Declara o pacote dao do projeto

import app.model.Usuario; // Importa a classe Usuario
import app.util.DBUtil; // Importa a classe utilitária para conexão com o banco

import java.sql.*; // Importa classes JDBC: Connection, Statement, PreparedStatement, ResultSet, SQLException
import java.util.ArrayList; // Importa ArrayList para armazenar listas de usuários
import java.util.List; // Importa List para trabalhar com listas

public class UsuarioDAO { // Classe responsável por realizar operações CRUD no banco para a entidade
                          // Usuario

    public List<Usuario> getUsuarios() {
        // Método que retorna todos os usuários do banco
        List<Usuario> lista = new ArrayList<>();
        // Cria uma lista vazia para armazenar os usuários
        String sql = "SELECT * FROM Usuario";
        // SQL para selecionar todos os registros da tabela Usuario
        try (Connection conn = DBUtil.getConnection();
                // Obtém a conexão com o banco
                Statement stmt = conn.createStatement();
                // Cria um Statement para executar a query
                ResultSet rs = stmt.executeQuery(sql)) {
            // Executa a query e retorna o resultado em um ResultSet
            while (rs.next()) {
                // Percorre cada registro retornado
                Usuario u = new Usuario();
                // Cria um novo objeto Usuario
                u.setId(rs.getInt("id"));
                // Define o ID do usuário
                u.setNome(rs.getString("nome"));
                // Define o nome do usuário
                u.setEmail(rs.getString("email"));
                // Define o email do usuário
                u.setSenha(rs.getString("senha"));
                // Define a senha do usuário
                lista.add(u);
                // Adiciona o usuário na lista
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Se ocorrer erro, imprime o stack trace
        }
        return lista;
        // Retorna a lista de usuários
    }

    public void adicionarUsuario(Usuario usuario) {
        // Método para adicionar um novo usuário no banco
        String sql = "INSERT INTO Usuario (nome,email,senha) VALUES (?,?,?)";
        // SQL com parâmetros para inserir usuário
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            // Cria PreparedStatement para executar SQL com parâmetros
            ps.setString(1, usuario.getNome());
            // Define o primeiro parâmetro (nome)
            ps.setString(2, usuario.getEmail());
            // Define o segundo parâmetro (email)
            ps.setString(3, usuario.getSenha());
            // Define o terceiro parâmetro (senha)
            ps.executeUpdate();
            // Executa a inserção
        } catch (SQLException e) {
            e.printStackTrace();
            // Se ocorrer erro, imprime o stack trace
        }
    }

    public void editarUsuario(Usuario usuario) {
        // Método para atualizar um usuário existente
        String sql = "UPDATE Usuario SET nome=?,email=?,senha=? WHERE id=?";
        // SQL para atualizar os campos do usuário com base no ID
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getSenha());
            ps.setInt(4, usuario.getId());
            // Define os parâmetros para atualização
            ps.executeUpdate();
            // Executa a atualização
        } catch (SQLException e) {
            e.printStackTrace();
            // Se ocorrer erro, imprime o stack trace
        }
    }

    public void excluirUsuario(int id) {
        // Método para remover um usuário do banco pelo ID
        String sql = "DELETE FROM Usuario WHERE id=?";
        // SQL para deletar usuário com base no ID
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            // Define o parâmetro ID
            ps.executeUpdate();
            // Executa a exclusão
        } catch (SQLException e) {
            e.printStackTrace();
            // Se ocorrer erro, imprime o stack trace
        }
    }
}
