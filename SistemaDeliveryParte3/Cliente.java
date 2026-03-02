package SistemaDeliveryParte3;

public class  Cliente {
    private String nome;
    private String telefone;

    public Cliente(String nome, String telefone) {
        if (nome == null || nome.isEmpty() || telefone == null || telefone.isEmpty()) {
            System.out.println("Nome ou Telefone não pode ser nullo");
        }
        this.nome = nome;
        this.telefone = telefone;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + this.nome + " | Telefone: " + this.telefone);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
