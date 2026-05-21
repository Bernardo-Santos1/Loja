public class LojaPix extends Loja {
    public LojaPix(Transportadora transportadora) {
        super(transportadora);
    }

    @Override
    public boolean receberPagamento(double valor) {
        System.out.println("📱 Processando chave PIX no valor de R$ " + valor + "...");
        return true;
    }
}
