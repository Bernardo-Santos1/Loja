public class Servico implements Vendavel {
    private double preco;
    private String descricao;
    private int garantiaEmMeses;

    public Servico(double preco, String descricao, int garantiaEmMeses) {
        this.preco = preco;
        this.descricao = descricao;
        this.garantiaEmMeses = garantiaEmMeses;
    }

    @Override
    public double getPreco() { return preco; }

    @Override
    public String getDescricao() { return descricao; }

    public int getGarantiaEmMeses() { return garantiaEmMeses; }

    public void setPreco(double preco) { this.preco = preco; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setGarantiaEmMeses(int garantiaEmMeses) { this.garantiaEmMeses = garantiaEmMeses; }
}
