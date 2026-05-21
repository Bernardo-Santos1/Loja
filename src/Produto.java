public class Produto implements Vendavel {
    private double preco;
    private String descricao;
    private String marca;

    public Produto(double preco, String descricao, String marca) {
        this.preco = preco;
        this.descricao = descricao;
        this.marca = marca;
    }

    @Override
    public double getPreco() { return preco; }

    @Override
    public String getDescricao() { return descricao; }

    public String getMarca() { return marca; }

    public void setPreco(double preco) { this.preco = preco; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setMarca(String marca) { this.marca = marca; }
}
