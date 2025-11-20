package app.controller; // Declara o pacote controller do projeto

import app.dao.UsuarioDAO; // Importa a classe UsuarioDAO para operações de banco
import app.model.Usuario; // Importa a classe Usuario
import javafx.collections.FXCollections; // Importa FXCollections para criar listas observáveis
import javafx.collections.ObservableList; // Importa ObservableList, lista que atualiza a tabela automaticamente
import javafx.fxml.FXML; // Importa a anotação @FXML para vincular elementos do FXML
import javafx.fxml.FXMLLoader; // Importa FXMLLoader para carregar arquivos FXML
import javafx.scene.Scene; // Importa Scene para criar a cena do formulário
import javafx.scene.control.*; // Importa controles JavaFX como TableView, TableColumn, etc.
import javafx.stage.Modality; // Importa Modality para definir janela modal
import javafx.stage.Stage; // Importa Stage, a janela do JavaFX

public class UsuarioController { // Controller da aba Usuários

    @FXML
    private TableView<Usuario> tabelaUsuarios;
    // Tabela que exibe os usuários cadastrados
    @FXML
    private TableColumn<Usuario, Integer> colId;
    // Coluna do ID do usuário
    @FXML
    private TableColumn<Usuario, String> colNome;
    // Coluna do nome do usuário
    @FXML
    private TableColumn<Usuario, String> colEmail;
    // Coluna do email do usuário

    private UsuarioDAO usuarioDAO;
    // Objeto DAO para manipulação de dados no banco

    @FXML
    public void initialize() {
        // Método chamado automaticamente após o carregamento do FXML
        usuarioDAO = new UsuarioDAO();
        // Inicializa o DAO

        colId.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getId()).asObject());
        // Vincula a coluna ID ao atributo id do objeto Usuario
        colNome.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getNome()));
        // Vincula a coluna Nome ao atributo nome do objeto Usuario
        colEmail.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getEmail()));
        // Vincula a coluna Email ao atributo email do objeto Usuario

        carregarUsuarios();
        // Carrega os usuários do banco e popula a tabela
    }

    private void carregarUsuarios() {
        // Método para atualizar a tabela com os usuários do banco
        ObservableList<Usuario> lista = FXCollections.observableArrayList(usuarioDAO.getUsuarios());
        // Converte a lista de usuários do DAO em ObservableList
        tabelaUsuarios.setItems(lista);
        // Define a lista observável na tabela
    }

    @FXML
    private void adicionarUsuario() {
        // Método chamado ao clicar no botão Adicionar
        abrirFormulario(null);
        // Abre o formulário vazio para cadastrar um novo usuário
    }

    @FXML
    private void editarUsuario() {
        // Método chamado ao clicar no botão Editar
        Usuario selecionado = tabelaUsuarios.getSelectionModel().getSelectedItem();
        // Obtém o usuário selecionado na tabela
        if (selecionado != null)
            abrirFormulario(selecionado);
        // Se houver usuário selecionado, abre o formulário preenchido para edição
    }

    @FXML
    private void excluirUsuario() {
        // Método chamado ao clicar no botão Excluir
        Usuario selecionado = tabelaUsuarios.getSelectionModel().getSelectedItem();
        // Obtém o usuário selecionado na tabela
        if (selecionado != null) {
            usuarioDAO.excluirUsuario(selecionado.getId());
            // Remove o usuário do banco
            carregarUsuarios();
            // Atualiza a tabela após exclusão
        }
    }

    private void abrirFormulario(Usuario usuario) {
        // Método que abre o formulário de adicionar/editar usuário
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/UsuarioForm.fxml"));
            // Carrega o FXML do formulário de usuário
            Stage stage = new Stage();
            // Cria uma nova janela (Stage)
            stage.setScene(new Scene(loader.load()));
            // Define a cena do Stage com o FXML carregado
            stage.initModality(Modality.APPLICATION_MODAL);
            // Define a janela como modal, bloqueando interação com a principal
            UsuarioFormController controller = loader.getController();
            // Obtém o controller do formulário
            controller.setUsuario(usuario);
            // Passa o usuário para o formulário (null se for novo)
            stage.showAndWait();
            // Mostra a janela e espera até que seja fechada
            carregarUsuarios();
            // Atualiza a tabela de usuários após fechar o formulário
        } catch (Exception e) {
            e.printStackTrace();
            // Imprime erros caso ocorra algum problema ao abrir o formulário
        }
    }
}
