package SistemaDeliveryParte5.model;

public class Restaurante {
     private String nome;
     private String endereco;
     private String categoria;

     public Restaurante(String nome, String endereco, String categoria) {
         if (nome == null || nome.isEmpty()) {
             throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
         }
         this.nome = nome;
         this.endereco = endereco;
         this.categoria = categoria;
     }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    void MostrarInformacoes() {
        System.out.println("Nome :" + nome);
        System.out.println("Endereco :" + endereco);
        System.out.println("Categoria :" + categoria);
    }
}
