public class LojaCripto extends Loja {
    public LojaCripto(Transportadora transportadora) {
        super(transportadora);
    }

    @Override
    public boolean receberPagamento(double valor) {
        System.out.println("🔄 Processando transação em Criptomoedas no valor de R$ " + valor + "...");
        return true;
    }
}
