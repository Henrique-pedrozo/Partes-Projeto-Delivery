package SistemaDeliveryParte2;

public class Main {
    public static void main(String[] args) {
        SistemaDelivery sistema = new SistemaDelivery();

        Cliente cliente1 = new Cliente();
        cliente1.nome = "Ana Silva";
        cliente1.telefone = "99999-1111";

        Cliente cliente2 = new Cliente();
        cliente2.nome = "Carlos Eduardo";
        cliente2.telefone = "98888-2222";

        Restaurante restaurante1 = new Restaurante();
        restaurante1.setNome("Pizzaria do Mario");

        Restaurante restaurante2 = new Restaurante();
        restaurante2.setNome("Hamburgueria Texas");

        sistema.criarPedido(cliente1, restaurante1, 85.50);
        sistema.criarPedido(cliente2, restaurante2, 42.00);


        sistema.listarPedidos();
    }
}