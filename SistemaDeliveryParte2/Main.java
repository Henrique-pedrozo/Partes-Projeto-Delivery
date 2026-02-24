package SistemaDeliveryParte2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaDelivery sistemaDelivery = new SistemaDelivery();
        System.out.println("Quantos pedidos deseja criar?");
        int cont = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < cont; i++) {
            sistemaDelivery.criarPedido();
        }

        sistemaDelivery.listarPedidos();
        sc.close();
    }
}
