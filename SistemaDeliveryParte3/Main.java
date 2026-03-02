package SistemaDeliveryParte3;

public class Main {
    public static void main(String[] args) {
        SistemaDelivery sistema = new SistemaDelivery();
        Cliente cliente1 = new Cliente("Ana Silva","99999-1111");
        Cliente cliente2 = new Cliente("Carlos Eduardo", "98888-2222");

        Restaurante restaurante1 = new Restaurante("Pizzaria do Mario", "Rua Joaquim do Limpo, 123", "Italiana");

        Restaurante restaurante2 = new Restaurante("Hamburgueria Texas", "Rua Burrito lindo, 123", "Mexicana");



        sistema.criarPedido(cliente1, restaurante1, 85.50);
        sistema.criarPedido(cliente2, restaurante2, 42.00);

        System.out.println("======================");
        sistema.listarPedidos();
    }
}