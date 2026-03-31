package SistemaDeliveryParte5.service;

public class EntregaBicicleta implements Entregavel {
    @Override
    public void realizarEntrega() {
        System.out.println("Entrega ecológica realizada por bicicleta");
    }
}
