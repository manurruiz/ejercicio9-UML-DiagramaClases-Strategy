package es.gimbernat;

public class EnvioGratis implements EstrategiaEnvio {
    @Override
    public double calcularCoste(Pedido pedido) {
        if (pedido.getImporte() >= 50) {
            return 0;
        } else {
            return 4.99;
        }
    }
}