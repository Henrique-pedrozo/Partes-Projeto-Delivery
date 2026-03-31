package SistemaDeliveryParte5.model;

public class Entregador extends Usuario {

    public Entregador(String nome, String email, String telefone) {
        super(nome, email, telefone);
        if (nome == null || nome.isEmpty() || telefone == null || telefone.isEmpty()) {
            System.out.println("Nome do entregador ou o telefone não pode ser nulo ou vazio");
        }
    }

    @Override
    public void exibirDados() {
        System.out.println("Entregador: " + this.getNome()+ " | Email: " + this.getEmail()+ " | Telefone: " + this.getTelefone());
    }

}
