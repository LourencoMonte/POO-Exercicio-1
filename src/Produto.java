public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
        setPreco(preco);
    }

    public  String getNome() { return nome; }
    public  double getPreco() { return preco; }
    public  int getQuantidade() { return quantidade; }

    public void setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        }
    }
}