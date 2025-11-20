package app.model; // Declara o pacote model do projeto

public class Jogo { // Classe que representa um jogo no sistema

    private int id; // Atributo para armazenar o ID do jogo
    private String nome; // Atributo para armazenar o nome do jogo
    private String plataforma; // Atributo para armazenar a plataforma do jogo (ex: PS5, PC)
    private double preco; // Atributo para armazenar o preço do jogo

    public Jogo() {
        // Construtor vazio (padrão) que permite criar um objeto Jogo sem inicializar
        // atributos
    }

    public Jogo(int id, String nome, String plataforma, double preco) {
        // Construtor que inicializa todos os atributos do jogo
        this.id = id; // Atribui o ID informado ao atributo id
        this.nome = nome; // Atribui o nome informado ao atributo nome
        this.plataforma = plataforma; // Atribui a plataforma informada ao atributo plataforma
        this.preco = preco; // Atribui o preço informado ao atributo preco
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

    public String getPlataforma() {
        return plataforma; // Retorna o valor do atributo plataforma
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma; // Define o valor do atributo plataforma
    }

    public double getPreco() {
        return preco; // Retorna o valor do atributo preco
    }

    public void setPreco(double preco) {
        this.preco = preco; // Define o valor do atributo preco
    }
}
