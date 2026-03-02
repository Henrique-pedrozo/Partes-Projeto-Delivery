package SistemaDeliveryParte2;

import java.util.ArrayList;
import java.util.List;

public class SistemaDelivery {
    List<Pedido> listaDePedidos = new ArrayList<>();

    public void criarPedido(Cliente c, Restaurante r, double valor) {
        Pedido pedido = new Pedido();
        pedido.cliente = c;
        pedido.restaurante = r;
        pedido.valorTotal = valor;

        listaDePedidos.add(pedido);
        System.out.println("Pedido criado com sucesso para o cliente: " + c.getNome());
    }

    public void listarPedidos() {
        if (listaDePedidos.isEmpty()) {
            System.out.println("Nenhum pedido foi feito");
        }
        System.out.println("----Listando pedidos-----");
        for (Pedido p : listaDePedidos) {
            System.out.println("Cliente: " + p.cliente.getNome() + " | Valor: R$ " + p.valorTotal);
        }
    }

   /* private Cliente lerDadosCliente() {
        Cliente cliente = new Cliente();
        System.out.println("Digite o nome do cliente: ");
        cliente.nome = sc.nextLine();
        System.out.println("Digite o telefone do cliente: ");
        cliente.telefone = sc.nextLine();
        return cliente;
    }*/

   /* private Restaurante lerDadosRestaurante() {
        Restaurante restaurante = new Restaurante();
        System.out.println("Digite o nome do restaurante");
        restaurante.setNome(sc.nextLine());
        return restaurante;
    }*/

}