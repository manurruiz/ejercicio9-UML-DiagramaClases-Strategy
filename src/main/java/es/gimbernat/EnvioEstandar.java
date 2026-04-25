package es.gimbernat;

public class EnvioEstandar implements EstrategiaEnvio {
    @Override
    public double calcularCoste(Pedido pedido) {
        return 3.99;
    }
}