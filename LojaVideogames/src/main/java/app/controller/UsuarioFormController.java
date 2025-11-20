package app.controller; // Declara o pacote controller do projeto

import app.dao.UsuarioDAO; // Importa a classe UsuarioDAO para manipulação de dados
import app.model.Usuario; // Importa a classe Usuario
import javafx.fxml.FXML; // Importa a anotação @FXML para vincular elementos do FXML
import javafx.scene.control.TextField; // Importa TextField para capturar dados do usuário
import javafx.scene.control.PasswordField; // Importa PasswordField para capturar senhas
import javafx.stage.Stage; // Importa Stage para manipular a janela

public class UsuarioFormController { // Controller do formulário de adicionar/editar usuários

    @FXML
    private TextField txtNome;
    // Campo de texto para o nome do usuário
    @FXML
    private TextField txtEmail;
    // Campo de texto para o email do usuário
    @FXML
    private PasswordField txtSenha;
    // Campo de senha para o usuário

    private UsuarioDAO usuarioDAO;
    // Objeto DAO para manipulação de dados no banco
    private Usuario usuario;
    // Objeto Usuario que será editado ou criado

    public void setUsuario(Usuario usuario) {
        // Método chamado pelo controller principal para passar o usuário selecionado
        this.usuario = usuario;
        // Armazena o usuário recebido
        if (usuario != null) {
            // Se o usuário não for nulo, preenche os campos com os dados existentes
            txtNome.setText(usuario.getNome());
            // Define o nome do usuário no campo de texto
            txtEmail.setText(usuario.getEmail());
            // Define o email do usuário no campo de texto
            txtSenha.setText(usuario.getSenha());
            // Define a senha do usuário no campo de senha
        }
    }

    @FXML
    public void initialize() {
        // Método chamado automaticamente após o carregamento do FXML
        usuarioDAO = new UsuarioDAO();
        // Inicializa o DAO
    }

    @FXML
    private void salvarUsuario() {
        // Método chamado ao clicar no botão Salvar
        if (usuario == null)
            usuario = new Usuario();
        // Se for um novo usuário, cria um objeto Usuario
        usuario.setNome(txtNome.getText());
        // Define o nome do usuário com o valor do campo de texto
        usuario.setEmail(txtEmail.getText());
        // Define o email do usuário com o valor do campo de texto
        usuario.setSenha(txtSenha.getText());
        // Define a senha do usuário com o valor do campo de senha

        if (usuario.getId() == 0)
            usuarioDAO.adicionarUsuario(usuario);
        // Se o ID for 0, adiciona um novo usuário no banco
        else
            usuarioDAO.editarUsuario(usuario);
        // Caso contrário, edita o usuário existente no banco

        fechar();
        // Fecha o formulário após salvar
    }

    @FXML
    private void cancelar() {
        // Método chamado ao clicar no botão Cancelar
        fechar();
        // Fecha o formulário sem salvar
    }

    private void fechar() {
        // Método para fechar a janela
        Stage stage = (Stage) txtNome.getScene().getWindow();
        // Obtém a janela atual a partir de um dos campos do formulário
        stage.close();
        // Fecha a janela
    }
}
