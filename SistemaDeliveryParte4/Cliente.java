package SistemaDeliveryParte4;

public class  Cliente extends Usuario{

    public Cliente(String nome, String telefone, String email) {
        super(nome, email, telefone);
        if (nome == null || nome.isEmpty() || telefone == null || telefone.isEmpty()) {
            System.out.println("Nome ou Telefone não pode ser nullo");
        }
        this.setNome(nome);
        this.setTelefone(telefone);
    }

    @Override
    public void exibirDados() {
        System.out.println("Cliente: " + this.getNome()+ " | Email: " + this.getEmail()+ " | Telefone: " + this.getTelefone());
    }
}
