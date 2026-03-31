package SistemaDeliveryParte5.app;

import SistemaDeliveryParte5.model.Cliente;
import SistemaDeliveryParte5.model.Entregador;
import SistemaDeliveryParte5.model.Restaurante;
import SistemaDeliveryParte5.model.Usuario;
import SistemaDeliveryParte5.service.EntregaBicicleta;
import SistemaDeliveryParte5.service.EntregaMoto;
import SistemaDeliveryParte5.service.Entregavel;
import SistemaDeliveryParte5.service.SistemaDelivery;

public class Main {
    public static void main(String[] args) {
        SistemaDelivery sistema = new SistemaDelivery();
        Cliente cliente1 = new Cliente("Ana Silva","99999-1111", "anas@gmail.com");
        Cliente cliente2 = new Cliente("Carlos Eduardo", "98888-2222", "carlos@gmail.com");
        Entregador entregador1 = new Entregador("Jose", "j123@gmail.com", "99999-9999");
        Entregador entregador2 = new Entregador("Roberto", "r1232@gmail.com", "98888-8888");

        Restaurante restaurante1 = new Restaurante("Pizzaria do Mario", "Rua Joaquim do Limpo, 123", "Italiana");
        Restaurante restaurante2 = new Restaurante("Hamburgueria Texas", "Rua Burrito lindo, 123", "Mexicana");

        Entregavel entregaRapida = new EntregaMoto();
        Entregavel entregaEco = new EntregaBicicleta();

        Usuario[] usuarios = {cliente1, cliente2, entregador1, entregador2};
        System.out.println("--------------Usuarios---------------");
        for (Usuario usuario : usuarios) {
            usuario.exibirDados();
        }
        System.out.println("===================================================");

        sistema.criarPedido(cliente1, restaurante1, entregador1,85.50, entregaRapida);
        sistema.criarPedido(cliente2, restaurante2, entregador2,42.00, entregaEco);

        System.out.println("======================");
        sistema.listarPedidos();
    }
}