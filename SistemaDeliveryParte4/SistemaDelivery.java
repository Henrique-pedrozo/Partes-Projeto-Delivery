package SistemaDeliveryParte4;

import java.util.ArrayList;
import java.util.List;

public class SistemaDelivery {
    private List<Pedido> listaDePedidos = new ArrayList<>();

    public void criarPedido(Cliente c, Restaurante r, Entregador e,double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do pedido deve ser maior que zero");
        }
        if (c == null || r == null || e == null) {
            throw new IllegalArgumentException("O cliente, restaurante e entregador devem ser informados");
        }

        Pedido pedido = new Pedido(c, r, e ,valor);

        pedido.setValorTotal(valor);

        listaDePedidos.add(pedido);
        System.out.println("Pedido criado com sucesso para o cliente: " + c.getNome());
    }

    public void listarPedidos() {
        if (listaDePedidos.isEmpty()) {
            System.out.println("Nenhum pedido foi feito");
            return;
        }
        System.out.println("----Listando pedidos-----");
        for (Pedido p : listaDePedidos) {
            System.out.println("ID: " + p.getId() +
                    " | Cliente: " + p.getCliente().getNome() +
                    " | Restaurante: " + p.getRestaurante().getNome() +
                    " | Entregador: " + p.getEntregador().getNome() +
                    " | Valor: R$ " + p.getValorTotal());

        }
    }

    public List<Pedido> getListaDePedidos() {
        return listaDePedidos;
    }

    public void setListaDePedidos(List<Pedido> listaDePedidos) {
        this.listaDePedidos = listaDePedidos;
    }
}