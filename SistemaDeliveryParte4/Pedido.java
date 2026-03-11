package SistemaDeliveryParte4;

public class Pedido {
    private static int contadorGlobal = 0;
    private int id;

    private Cliente cliente;
    private Restaurante restaurante;
    private Entregador entregador;

    private double valorTotal;

    public Pedido(Cliente cliente, Restaurante restaurante, Entregador entregador,double valorTotal) {
        contadorGlobal++;
        this.id = contadorGlobal;

        this.cliente = cliente;
        this.entregador = entregador;
        this.restaurante = restaurante;
        this.valorTotal = valorTotal;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    public static int getContadorGlobal() {
        return contadorGlobal;
    }

    public static void setContadorGlobal(int contadorGlobal) {
        Pedido.contadorGlobal = contadorGlobal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public Entregador getEntregador() {
        return entregador;
    }

    public void setEntregador(Entregador entregador) {
        this.entregador = entregador;
    }



}
