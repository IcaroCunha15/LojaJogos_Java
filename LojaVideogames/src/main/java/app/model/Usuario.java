package app.model; // Declara o pacote model do projeto

public class Usuario { // Classe que representa um usuário no sistema

    private int id; // Atributo para armazenar o ID do usuário
    private String nome; // Atributo para armazenar o nome do usuário
    private String email; // Atributo para armazenar o email do usuário
    private String senha; // Atributo para armazenar a senha do usuário

    public Usuario() {
        // Construtor vazio (padrão) que permite criar um objeto Usuario sem inicializar
        // atributos
    }

    public Usuario(int id, String nome, String email, String senha) {
        // Construtor que inicializa todos os atributos do usuário
        this.id = id; // Atribui o ID informado ao atributo id
        this.nome = nome; // Atribui o nome informado ao atributo nome
        this.email = email; // Atribui o email informado ao atributo email
        this.senha = senha; // Atribui a senha informada ao atributo senha
    }

    public int getId() {
        return id; // Retorna o valor do atributo id
    }

    public void setId(int id) {
        this.id = id; // Define o valor do atributo id
    }

    public String getNome() {
        return nome; // Retorna o valor do atributo nome
    }

    public void setNome(String nome) {
        this.nome = nome; // Define o valor do atributo nome
    }

    public String getEmail() {
        return email; // Retorna o valor do atributo email
    }

    public void setEmail(String email) {
        this.email = email; // Define o valor do atributo email
    }

    public String getSenha() {
        return senha; // Retorna o valor do atributo senha
    }

    public void setSenha(String senha) {
        this.senha = senha; // Define o valor do atributo senha
    }
}
