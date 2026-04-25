package es.gimbernat;

public class EnvioUrgente implements EstrategiaEnvio {
    @Override
    public double calcularCoste(Pedido pedido) {
        return 5.99 + (1.20 * pedido.getPeso());
    }
}