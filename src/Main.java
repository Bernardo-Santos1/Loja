public class Main {
    public static void main(String[] args) {
        Transportadora correios = new Transportadora();

        Loja minhaLoja = new LojaPix(correios);

        Livro livro = new Livro(45.90, "O Senhor dos Anéis", "HarperCollins", 1200, 1.5);
        Carro carro = new Carro(120000.0, "Honda Civic", "Honda");
        Servico servico = new Servico(500.0, "Formatação de PC", 6);

        System.out.println("--- CADASTRANDO ITENS ---");
        minhaLoja.cadastrarItem(livro);
        minhaLoja.cadastrarItem(carro);
        minhaLoja.cadastrarItem(servico);
        System.out.println();

        System.out.println("--- REALIZANDO VENDAS ---");
        minhaLoja.vender("O Senhor dos Anéis");
        System.out.println();

        minhaLoja.vender("Honda Civic");
        System.out.println();

        minhaLoja.vender("Formatação de PC");
    }
}
