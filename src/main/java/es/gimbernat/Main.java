package es.gimbernat;
public class Main {
    public static void main(String[] args) {

        Pedido p1 = new Pedido(1, "Ana", 30, 2);
        Pedido p2 = new Pedido(2, "Luis", 80, 5);
        Pedido p3 = new Pedido(3, "Marta", 45, 1);
        Pedido p4 = new Pedido(4,"Pepe",70,3);
        Pedido p5 = new Pedido(5, "Atoine", 80, 5);

        p1.setEstrategia(new EnvioEstandar());
        p2.setEstrategia(new EnvioUrgente());
        p3.setEstrategia(new EnvioGratis());
        p4.setEstrategia(new EnvioGratis());
        p5.setEstrategia(new EnvioInternacional());

        System.out.println(p1 + " Envío: " + p1.calcularEnvio() + "€");
        System.out.println(p2 + " Envío: " + p2.calcularEnvio() + "€");
        System.out.println(p3 + " Envío: " + p3.calcularEnvio() + "€");
        System.out.println(p4 + " Envio: " + p4.calcularEnvio() + "€");
        System.out.println(p5 + " Envio: " + p5.calcularEnvio() + "€");
    }
}
