package TAREFA2;

//cliente é  a super classe - classe pai
public class Cliente {
    private String nome;
    private String email;

    //construtor que recebe nome e e-mail
    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

}





//private e colocar get e set ---> se chama encapsulamento