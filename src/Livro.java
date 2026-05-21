public class Livro extends Produto implements Transportavel {
    private int numeroDePaginas;
    private double peso;

    public Livro(double preco, String descricao, String marca, int numeroDePaginas, double peso) {
        super(preco, descricao, marca);
        this.numeroDePaginas = numeroDePaginas;
        this.peso = peso;
    }

    public int getNumeroDePaginas() { return numeroDePaginas; }
    public void setNumeroDePaginas(int numeroDePaginas) { this.numeroDePaginas = numeroDePaginas; }

    public void setPeso(double peso) { this.peso = peso; }

    @Override
    public double getPeso() { return peso; }
}