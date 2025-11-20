package app.dao; // Declara o pacote dao do projeto

import app.model.Jogo; // Importa a classe Jogo
import app.util.DBUtil; // Importa a classe utilitária para conexão com o banco

import java.sql.*; // Importa classes JDBC: Connection, Statement, PreparedStatement, ResultSet, SQLException
import java.util.ArrayList; // Importa ArrayList para armazenar listas de jogos
import java.util.List; // Importa List para trabalhar com listas

public class JogoDAO { // Classe responsável por realizar operações CRUD no banco para a entidade Jogo

    public List<Jogo> getJogos() {
        // Método que retorna todos os jogos do banco
        List<Jogo> lista = new ArrayList<>();
        // Cria uma lista vazia para armazenar os jogos
        String sql = "SELECT * FROM Jogo";
        // SQL para selecionar todos os registros da tabela Jogo
        try (Connection conn = DBUtil.getConnection();
                // Obtém a conexão com o banco
                Statement stmt = conn.createStatement();
                // Cria um Statement para executar a query
                ResultSet rs = stmt.executeQuery(sql)) {
            // Executa a query e retorna o resultado em um ResultSet
            while (rs.next()) {
                // Percorre cada registro retornado
                Jogo j = new Jogo();
                // Cria um novo objeto Jogo
                j.setId(rs.getInt("id"));
                // Define o ID do jogo
                j.setNome(rs.getString("nome"));
                // Define o nome do jogo
                j.setPlataforma(rs.getString("plataforma"));
                // Define a plataforma do jogo
                j.setPreco(rs.getDouble("preco"));
                // Define o preço do jogo
                lista.add(j);
                // Adiciona o jogo na lista
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Se ocorrer erro, imprime o stack trace
        }
        return lista;
        // Retorna a lista de jogos
    }

    public void adicionarJogo(Jogo jogo) {
        // Método para adicionar um novo jogo no banco
        String sql = "INSERT INTO Jogo (nome,plataforma,preco) VALUES (?,?,?)";
        // SQL com parâmetros para inserir jogo
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            // Cria PreparedStatement para executar SQL com parâmetros
            ps.setString(1, jogo.getNome());
            // Define o primeiro parâmetro (nome)
            ps.setString(2, jogo.getPlataforma());
            // Define o segundo parâmetro (plataforma)
            ps.setDouble(3, jogo.getPreco());
            // Define o terceiro parâmetro (preço)
            ps.executeUpdate();
            // Executa a inserção
        } catch (SQLException e) {
            e.printStackTrace();
            // Se ocorrer erro, imprime o stack trace
        }
    }

    public void editarJogo(Jogo jogo) {
        // Método para atualizar um jogo existente
        String sql = "UPDATE Jogo SET nome=?,plataforma=?,preco=? WHERE id=?";
        // SQL para atualizar os campos do jogo com base no ID
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, jogo.getNome());
            ps.setString(2, jogo.getPlataforma());
            ps.setDouble(3, jogo.getPreco());
            ps.setInt(4, jogo.getId());
            // Define os parâmetros para atualização
            ps.executeUpdate();
            // Executa a atualização
        } catch (SQLException e) {
            e.printStackTrace();
            // Se ocorrer erro, imprime o stack trace
        }
    }

    public void excluirJogo(int id) {
        // Método para remover um jogo do banco pelo ID
        String sql = "DELETE FROM Jogo WHERE id=?";
        // SQL para deletar jogo com base no ID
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
