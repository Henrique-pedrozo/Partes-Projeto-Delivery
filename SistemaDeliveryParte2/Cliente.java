package SistemaDeliveryParte2;

public class Cliente {
    String nome;
    String telefone;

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
