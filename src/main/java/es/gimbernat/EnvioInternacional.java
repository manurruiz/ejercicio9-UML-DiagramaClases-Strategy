package es.gimbernat;

public class EnvioInternacional implements EstrategiaEnvio {
    @Override
    public double calcularCoste(Pedido pedido) {
        return 10 + (2 * pedido.getPeso());
    }
}