package SistemaDeliveryParte4;

public class Main {
    public static void main(String[] args) {
        SistemaDelivery sistema = new SistemaDelivery();
        Cliente cliente1 = new Cliente("Ana Silva","99999-1111", "anas@gmail.com");
        Cliente cliente2 = new Cliente("Carlos Eduardo", "98888-2222", "carlos@gmail.com");
        Entregador entregador1 = new Entregador("Jose", "j123@gmail.com", "99999-9999");
        Entregador entregador2 = new Entregador("Roberto", "r1232@gmail.com", "98888-8888");

        Restaurante restaurante1 = new Restaurante("Pizzaria do Mario", "Rua Joaquim do Limpo, 123", "Italiana");
        Restaurante restaurante2 = new Restaurante("Hamburgueria Texas", "Rua Burrito lindo, 123", "Mexicana");

        System.out.println("--------------Cliente---------------");
        cliente1.exibirDados();
        cliente2.exibirDados();
        System.out.println("--------------Entregador---------------");
        entregador1.exibirDados();
        entregador2.exibirDados();
        System.out.println("===================================================");

        sistema.criarPedido(cliente1, restaurante1, entregador1,85.50);
        sistema.criarPedido(cliente2, restaurante2, entregador2,42.00);

        System.out.println("======================");
        sistema.listarPedidos();
    }
}