package SistemaDeliveryParte4;

public class Entregador extends Usuario{

    public Entregador(String nome, String email, String telefone) {
        if (nome == null || nome.isEmpty() || telefone == null || telefone.isEmpty()) {
            System.out.println("Nome do entregador ou o telefone não pode ser nulo ou vazio");
        }
        super(nome, email, telefone);
    }

    @Override
    public void exibirDados() {
        System.out.println("Entregador: " + this.getNome()+ " | Email: " + this.getEmail()+ " | Telefone: " + this.getTelefone());
    }

}
