public class Transportadora {
    public void transportar(Transportavel transportavel, String endereco) {
        System.out.println("📦 Transportando item (Peso: " + transportavel.getPeso()
                + "kg) para o endereço: " + endereco);
    }
}
