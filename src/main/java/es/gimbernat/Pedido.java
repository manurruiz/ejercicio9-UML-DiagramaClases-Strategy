package es.gimbernat;

public class Pedido {
    private int id;
    private String cliente;
    private double importe;
    private double peso;

    private EstrategiaEnvio estrategia;

    public Pedido(int id, String cliente, double importe, double peso) {
        this.id = id;
        this.cliente = cliente;
        this.importe = importe;
        this.peso = peso;
    }

    public void setEstrategia(EstrategiaEnvio estrategia) {
        this.estrategia = estrategia;
    }

    public double calcularEnvio() {
        return estrategia.calcularCoste(this);
    }


    public double getImporte() {
        return importe; }
    public double getPeso() {
        return peso; }

    @Override
    public String toString() {
        return "Pedido " + id + "  -Cliente: " + cliente + "  -Importe: " + importe +
                "€ -Peso: " + peso + "kg";
    }
}