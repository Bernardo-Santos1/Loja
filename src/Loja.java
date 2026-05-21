import java.util.ArrayList;

public abstract class Loja {

    private ArrayList<Vendavel> itensAVenda;
    private Transportadora transportadora;

    public Loja(Transportadora transportadora) {
        this.itensAVenda = new ArrayList<>();
        this.transportadora = transportadora;
    }

    public void cadastrarItem(Vendavel item) {
        itensAVenda.add(item);
        System.out.println("✅ Item cadastrado: " + item.getDescricao());
    }

    public void vender(String descricaoItem) {
        for (Vendavel item : itensAVenda) {
            if (item.getDescricao().equalsIgnoreCase(descricaoItem)) {

                if (receberPagamento(item.getPreco())) {
                    System.out.println("💰 Venda confirmada: " + item.getDescricao());

                    if (item instanceof Transportavel) {
                        transportadora.transportar((Transportavel) item, "Rua Fictícia, 123, Rio de Janeiro - RJ");
                    } else {
                        System.out.println("🛑 Aviso: Este item não é transportável. Retirada presencial ou serviço digital.");
                    }
                    return;
                } else {
                    System.out.println("❌ Falha no pagamento do item: " + item.getDescricao());
                    return;
                }
            }
        }
        System.out.println("⚠️ Produto/Serviço não encontrado na loja: " + descricaoItem);
    }
    public abstract boolean receberPagamento(double valor);
}