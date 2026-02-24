package SistemaDeliveryParte2;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaDelivery {
    Scanner sc = new Scanner(System.in);
    private List<Pedidos> listaDePedidos = new ArrayList<>();

    Pedidos criarPedido() {
        System.out.println("Criando Pedido");

        Cliente cliente = lerDadosCliente();
        Restaurante restaurante = lerDadosRestaurante();

        System.out.println("Digite o valor total do pedido:");
        double valorTotal = sc.nextDouble();
        sc.nextLine();

        Pedidos pedido = new Pedidos();
        pedido.cliente = cliente;
        pedido.restaurante = restaurante;
        pedido.valorTotal = valorTotal;

        listaDePedidos.add(pedido);
        return pedido;
    }

    public void listarPedidos() {
        if (listaDePedidos.isEmpty()) {
            System.out.println("Nenhum pedido foi feito");
        }
        System.out.println("----Listando pedidos-----");
        for (Pedidos p : listaDePedidos) {
            System.out.println("Cliente: " + p.cliente.nome + " | Valor: R$ " + p.valorTotal);
        }
    }

    private Cliente lerDadosCliente() {
        Cliente cliente = new Cliente();
        System.out.println("Digite o nome do cliente: ");
        cliente.nome = sc.nextLine();
        System.out.println("Digite o telefone do cliente: ");
        cliente.telefone = sc.nextLine();
        return cliente;
    }

    private Restaurante lerDadosRestaurante() {
        Restaurante restaurante = new Restaurante();
        System.out.println("Digite o nome do restaurante");
        restaurante.setNome(sc.nextLine());
        return restaurante;
    }

}